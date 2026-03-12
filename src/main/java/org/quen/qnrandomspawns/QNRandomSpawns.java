package org.quen.qnrandomspawns;

import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;
import io.lumine.xikage.mythicmobs.adapters.AbstractWorld;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.mobs.ActiveMob;
import io.lumine.xikage.mythicmobs.mobs.MythicMob;
import io.lumine.xikage.mythicmobs.mobs.entities.SpawnReason;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.quen.qnrandomspawns.api.CirculateApi;
import org.quen.qnrandomspawns.manager.MobManager;
import org.quen.qnrandomspawns.manager.TimingMobManager;
import org.quen.qnrandomspawns.network.Client;
import org.quen.qnrandomspawns.object.MobObject;
import org.quen.qnrandomspawns.object.TimingMobObject;
import org.quen.qnrandomspawns.papi.RandomSpawnsPapi;
import org.quen.qnrandomspawns.util.TimeUtils;

import java.util.*;

public final class QNRandomSpawns extends JavaPlugin {
    public static QNRandomSpawns main;
    private final Random random = new Random();
    private double spawnDistance;

    @Override
    public void onEnable() {
        main = this;
        Config.reload();
        if (!Client.authorization(main, "Mc80.starmc.cn", 42657, Config.config.getString("user"), Config.config.getString("authorization"))) {
            getLogger().severe("===================================");
            getLogger().severe(main.getName() + "插件授权失败！");
            getLogger().severe("===================================");
            main.getServer().getPluginManager().disablePlugin(this);
            return;
        } else {
            getLogger().info("§a§l" + main.getName() + "插件授权成功");
        }
        main.getCommand("RandomSpawns").setExecutor(new Commands());
        main.loadPapi();
        spawnDistance = Config.config.getDouble("distancesCanBeGenerated", 50.0);

        CirculateApi.runTaskTimerAsynchronously(main, () -> {
            if (Config.config.getBoolean("spawns", false)) {
                processTimingTick();
                processTick();
            }
        }, 20L);
    }

    private void processTimingTick() {
        for (TimingMobObject mobObject : TimingMobManager.mobObjects) {
            Map<Integer, String> week = mobObject.getWeek();
            Map<Integer, List<String>> commands = mobObject.getCommands();
            for (Integer i : week.keySet()) {
                if (TimeUtils.getDayOfWeek() == i || i == -1) {
                    Integer max = Collections.max(commands.keySet());
                    long countdownDisplay = TimeUtils.getCountdownDisplay(week.get(i), max);
                    for (Integer i1 : commands.keySet()) {
                        if (countdownDisplay == i1 - 1) {
                            main.getServer().getScheduler().runTask(main, () -> {
                                for (String executeCommand : commands.get(i1)) {
                                    executeCommand = PlaceholderAPI.setPlaceholders(null, executeCommand);
                                    executeCommand = executeCommand.replace("<mob_name>", MythicMobs.inst().getMobManager().getMythicMob(mobObject.getMobs()).getDisplayName().get());
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), executeCommand);
                                }
                            });
                        }
                    }
                }
                if ((TimeUtils.getDayOfWeek() == i || i == -1) && judgeTheTime(TimeUtils.getCurrentTime(), week.get(i))) {
                    spawnMob(mobObject);
                }
            }
        }
    }

    public static boolean judgeTheTime(String current, String refresh) {
        try {
            return current.compareTo(refresh) == 0;
        } catch (NullPointerException e) {
            return false;
        }
    }

    private void spawnMob(TimingMobObject mobObject) {
        for (int i = 0; i < mobObject.getAmount(); i++) {
            main.getServer().getScheduler().runTask(main, () -> MythicMobs.inst().getMobManager().getMythicMob(mobObject.getMobs()).spawn(mobObject.getLocation(), 0, SpawnReason.SUMMON));
        }
    }

    private void processTick() {
        updateCooling();
        processAllMobSpawning();
    }

    private void updateCooling() {
        for (MobObject mobObject : MobManager.mobObjects) {
            if (mobObject.getCooling() >= 0) {
                mobObject.setCooling(mobObject.getCooling() - 1);
            }
            if (mobObject.getWarmup() >= -1) {
                mobObject.setWarmup(mobObject.getWarmup() - 1);
            }
        }
    }

    private void processAllMobSpawning() {
        Collection<? extends Player> players = CirculateApi.getPlayers().values();
        for (Player player : players) {
            if (shouldSkipPlayer(player)) continue;

            for (MobObject mobObject : MobManager.mobObjects) {
                pullBack(mobObject);

                if (ceiling(mobObject)) continue;

                if (canSpawnMob(player, mobObject)) {
                    spawnMob(mobObject);
                }
            }
        }
    }

    private boolean shouldSkipPlayer(Player player) {
        return player == null || !player.isOnline() || player.isDead() || player.getGameMode() == GameMode.SPECTATOR;
    }

    private void pullBack(MobObject mobObject) {
        int pullBackRange = mobObject.getPullBackRange();
        if (pullBackRange > 0) {
            AbstractLocation abstractLocation = mobObject.getLocation();
            Location location = BukkitAdapter.adapt(abstractLocation);
            World world = location.getWorld();
            int range = pullBackRange + 3;
            double rangeSquared = range * range;

            try {
                List<AbstractEntity> entities = new ArrayList<>(MythicMobs.inst().getEntityManager().getLivingEntities(BukkitAdapter.adapt(world)));

                for (AbstractEntity entity : entities) {
                    if (!(entity instanceof LivingEntity)) {
                        continue;
                    }

                    if (entity instanceof Player) {
                        continue;
                    }

                    boolean isMob = true;

                    for (UUID uuid : mobObject.getEntityExists()) {
                        if (entity.getUniqueId().toString().equals(uuid.toString())) {
                            isMob = false;
                        }
                    }

                    if (isMob) {
                        continue;
                    }

                    if (location.distanceSquared(BukkitAdapter.adapt(entity.getLocation())) >= rangeSquared) {
                        main.getServer().getScheduler().runTask(main, () -> entity.teleport(BukkitAdapter.adapt(location)));
                    }
                }
            } catch (ConcurrentModificationException | NoSuchElementException ignored) {
            }
        }
    }

    private boolean ceiling(MobObject mobObject) {
        for (AbstractEntity entity : MythicMobs.inst().getEntityManager().getLivingEntities(mobObject.getLocation().getWorld())) {
            for (UUID uuid : mobObject.getEntityExists()) {
                if (entity.getUniqueId().toString().equals(uuid.toString())) {
                    if (entity.getHealth() > 0) {
                        return true;
                    }
                }
            }
        }
        mobObject.getEntityExists().clear();
        if (mobObject.getWarmup() < -1) {
            mobObject.setWarmup(mobObject.getWarmupMax() - 1);
        }
        return false;
    }

    private boolean canSpawnMob(Player player, MobObject mobObject) {
        if (mobObject.getCooling() >= 0) return false;
        if (mobObject.getWarmup() >= 0) return false;

        Location playerLoc = player.getLocation();
        Location mobLoc = BukkitAdapter.adapt(mobObject.getLocation());

        double dx = playerLoc.getX() - mobLoc.getX();
        double dz = playerLoc.getZ() - mobLoc.getZ();
        double distanceSquared = dx * dx + dz * dz;

        return distanceSquared <= (spawnDistance * spawnDistance);
    }

    private void spawnMob(MobObject mobObject) {
        int range = mobObject.getRange() - 2;
        AbstractWorld world = mobObject.getLocation().getWorld();

        List<String> mobList = Config.config.getConfigurationSection("mods").getStringList(mobObject.getMobs());

        int amount = mobObject.getAmount();

        for (int i = 0; i < amount; i++) {
            double x = mobObject.getLocation().getX() + random.nextInt(range * 2) - range;
            double z = mobObject.getLocation().getZ() + random.nextInt(range * 2) - range;

            AbstractLocation location = new AbstractLocation(world, x, mobObject.getLocation().getY(), z);
            String mobType = mobList.get(random.nextInt(mobList.size()));
            main.getServer().getScheduler().runTask(main, () -> {
                MythicMob mythicMob = MythicMobs.inst().getMobManager().getMythicMob(mobType);
                if (mythicMob != null) {
                    ActiveMob spawn = mythicMob.spawn(location, 0, SpawnReason.SUMMON);
                    mobObject.getEntityExists().add(spawn.getUniqueId());
                }
            });
        }

        mobObject.setCooling(mobObject.getCoolingMax() - 1);
    }

    @Override
    public void onDisable() {
        CirculateApi.unloadedTimeRun(main);
    }

    public void loadPapi() {
        new RandomSpawnsPapi().register();
    }
}
