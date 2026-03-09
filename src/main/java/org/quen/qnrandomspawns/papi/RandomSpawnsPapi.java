package org.quen.qnrandomspawns.papi;

import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.spawning.spawners.MythicSpawner;
import io.lumine.xikage.mythicmobs.spawning.spawners.SpawnerManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.qnrandomspawns.Config;
import org.quen.qnrandomspawns.manager.MobManager;
import org.quen.qnrandomspawns.object.MobObject;

import java.util.Collection;
import java.util.List;

public class RandomSpawnsPapi extends PlaceholderExpansion {

    @Override
    public String getIdentifier() {
        return "RandomSpawns";
    }

    @Override
    public String getAuthor() {
        return "";
    }

    @Override
    public String getVersion() {
        return "1.0.0";
    }

    @Override
    public String onRequest(OfflinePlayer player, String string) {
        io.lumine.xikage.mythicmobs.mobs.MobManager mobManager = MythicMobs.inst().getMobManager();
        SpawnerManager spawnerManager = MythicMobs.inst().getSpawnerManager();
        Collection<MythicSpawner> spawners = spawnerManager.getSpawners();
        try {
            String[] strings = string.split("_");
            if (strings.length == 2) {
                String[] split = strings[0].split("-");
                String type = split[0];
                String matching = split[1];
                if (strings[1].equalsIgnoreCase("id")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return spawner.getTypeName();
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                return mobObject.getKey();
                            }
                        }
                    }
                }
                if (strings[1].equalsIgnoreCase("name")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return mobManager.getMythicMob(spawner.getTypeName()).getDisplayName().get();
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                String mobs = null;
                                for (YamlConfiguration configuration : Config.mob) {
                                    ConfigurationSection section = configuration.getConfigurationSection(matching);
                                    if (section != null) {
                                        mobs = section.getString("mobs");
                                    }
                                }
                                List<String> list = Config.config.getConfigurationSection("mods").getStringList(mobs);
                                String names = null;
                                for (String typeName : list) {
                                    if (names != null) {
                                        names = names + "," + mobManager.getMythicMob(typeName).getDisplayName().get();
                                    } else {
                                        names = mobManager.getMythicMob(typeName).getDisplayName().get();
                                    }
                                }
                                return names;
                            }
                        }
                    }
                }
                if (strings[1].equalsIgnoreCase("cooldown")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return String.valueOf(spawner.getRemainingCooldownSeconds());
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                int max = Math.max(0, mobObject.getCooling());
                                return String.valueOf(max);
                            }
                        }
                    }
                }
                if (strings[1].equalsIgnoreCase("cooldownMax")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return String.valueOf(spawner.getCooldownSeconds());
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                return String.valueOf(mobObject.getCoolingMax());
                            }
                        }
                    }
                }
                if (strings[1].equalsIgnoreCase("warmup")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return String.valueOf(spawner.getRemainingWarmupSeconds());
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                int max = Math.max(0, mobObject.getWarmup());
                                return String.valueOf(max);
                            }
                        }
                    }
                }
                if (strings[1].equalsIgnoreCase("warmupMax")) {
                    if (type.equalsIgnoreCase("MythicMobs")) {
                        for (MythicSpawner spawner : spawners) {
                            if (spawner.getInternalName().equals(matching)) {
                                return String.valueOf(spawner.getWarmupSeconds());
                            }
                        }
                    } else if (type.equalsIgnoreCase("RandomSpawns")) {
                        for (MobObject mobObject : MobManager.mobObjects) {
                            if (mobObject.getKey().equals(matching)) {
                                return String.valueOf(mobObject.getWarmupMax());
                            }
                        }
                    }
                }
            }
        } catch (NullPointerException e) {
            return "找不到";
        }
        return "找不到";
    }
}
