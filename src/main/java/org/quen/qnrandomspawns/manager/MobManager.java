package org.quen.qnrandomspawns.manager;

import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.qnrandomspawns.Config;
import org.quen.qnrandomspawns.QNRandomSpawns;
import org.quen.qnrandomspawns.object.MobObject;

import java.util.ArrayList;
import java.util.List;

public class MobManager {
    public static List<MobObject> mobObjects = new ArrayList<>();

    public static void load() {
        mobObjects.clear();
        for (YamlConfiguration yml : Config.mob) {
            for (String key : yml.getKeys(true)) {
                if (!key.contains(".")) {
                    ConfigurationSection section = yml.getConfigurationSection(key);
                    mobObjects.add(new MobObject(
                            key,
                            section.getString("mobs"),
                            new AbstractLocation(BukkitAdapter.adapt(QNRandomSpawns.main.getServer().getWorld(section.getString("world"))), section.getDouble("x"), section.getDouble("y") + section.getDouble("yy"), section.getDouble("z")),
                            section.getInt("range"),
                            section.getInt("pullBackRange"),
                            section.getInt("amount"),
                            section.getInt("cooling"),
                            section.getInt("warmup")
                    ));
                }
            }
        }
    }
}
