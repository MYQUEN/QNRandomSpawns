package org.quen.qnrandomspawns.manager;

import eu.decentsoftware.holograms.api.DHAPI;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.spawning.spawners.MythicSpawner;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.qnrandomspawns.Config;
import org.quen.qnrandomspawns.object.MobObject;

import java.util.List;

public class DHManager {
    public static void load() {
        for (String name : Hologram.getCachedHologramNames()) {
            if (name.contains("RandomSpawns")) {
                DHAPI.removeHologram(name);
            }
        }
        int i = 0;
        for (YamlConfiguration configuration : Config.introduced) {
            for (String key : configuration.getKeys(true)) {
                if (!key.contains(".")) {
                    ConfigurationSection section = configuration.getConfigurationSection(key);
                    for (String spawn : section.getStringList("spawn")) {
                        String[] split = spawn.split("-");
                        if (split[0].equalsIgnoreCase("MythicMobs")) {
                            for (MythicSpawner spawner : MythicMobs.inst().getSpawnerManager().getSpawners()) {
                                if (spawner.getInternalName().equals(split[1])) {
                                    String name = "RandomSpawns_" + i++;
                                    List<String> list = section.getStringList("text");
                                    list.replaceAll(s -> s.replace("<id>", spawn));
                                    AbstractLocation location = new AbstractLocation(spawner.getLocation().getWorld(), spawner.getLocation().getX(), spawner.getLocation().getY(), spawner.getLocation().getZ());
                                    DHAPI.createHologram(name, BukkitAdapter.adapt(location.add(0, 2 + Config.config.getDouble("introducedY") + section.getDouble("introducedY"), 0)), list);
                                    break;
                                }
                            }
                        } else if (split[0].equalsIgnoreCase("RandomSpawns")) {
                            for (MobObject mobObject : MobManager.mobObjects) {
                                if (mobObject.getKey().equals(split[1])) {
                                    String name = "RandomSpawns_" + i++;
                                    List<String> list = section.getStringList("text");
                                    list.replaceAll(s -> s.replace("<id>", spawn));
                                    AbstractLocation location = new AbstractLocation(mobObject.getLocation().getWorld(), mobObject.getLocation().getX(), mobObject.getLocation().getY() + Config.config.getDouble("introducedY") + section.getDouble("introducedY"), mobObject.getLocation().getZ());
                                    DHAPI.createHologram(name, BukkitAdapter.adapt(location), list);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
