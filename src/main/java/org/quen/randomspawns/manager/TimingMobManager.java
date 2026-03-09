package org.quen.randomspawns.manager;

import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.randomspawns.Config;
import org.quen.randomspawns.RandomSpawns;
import org.quen.randomspawns.object.TimingMobObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimingMobManager {
    public static List<TimingMobObject> mobObjects = new ArrayList<>();

    public static void load() {
        mobObjects.clear();
        for (YamlConfiguration yml : Config.timingMob) {
            for (String key : yml.getKeys(true)) {
                if (!key.contains(".")) {
                    ConfigurationSection section = yml.getConfigurationSection(key);
                    Map<Integer, String> week = new HashMap<>();
                    ConfigurationSection weekSection = section.getConfigurationSection("week");
                    for (String i : weekSection.getKeys(true)) {
                        week.put(Integer.parseInt(i), weekSection.getString(i));
                    }
                    Map<Integer, List<String>> commands = new HashMap<>();
                    ConfigurationSection commandSection = section.getConfigurationSection("commands");
                    for (String i : commandSection.getKeys(true)) {
                        commands.put(Integer.parseInt(i), commandSection.getStringList(i));
                    }
                    mobObjects.add(new TimingMobObject(
                            key,
                            section.getString("mobs"),
                            new AbstractLocation(BukkitAdapter.adapt(RandomSpawns.main.getServer().getWorld(section.getString("world"))), section.getDouble("x"), section.getDouble("y") + section.getDouble("yy"), section.getDouble("z")),
                            week,
                            section.getInt("amount"),
                            commands
                    ));
                }
            }
        }
    }
}
