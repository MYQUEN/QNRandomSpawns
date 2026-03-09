package org.quen.qnrandomspawns;

import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.qnrandomspawns.manager.DHManager;
import org.quen.qnrandomspawns.manager.MobManager;
import org.quen.qnrandomspawns.manager.TimingMobManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Config {
    public static List<YamlConfiguration> introduced = new ArrayList<>();
    public static List<YamlConfiguration> mob = new ArrayList<>();
    public static List<YamlConfiguration> timingMob = new ArrayList<>();
    public static YamlConfiguration config;

    public static void reload() {
        if (!new File(QNRandomSpawns.main.getDataFolder(), "introduced").exists()) {
            QNRandomSpawns.main.saveResource("introduced/xxx.yml", false);
        }
        introduced.clear();
        for (File file : Objects.requireNonNull(new File(QNRandomSpawns.main.getDataFolder(), "introduced").listFiles())) {
            introduced.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(QNRandomSpawns.main.getDataFolder(), "mob").exists()) {
            QNRandomSpawns.main.saveResource("mob/xxx.yml", false);
        }
        mob.clear();
        for (File file : Objects.requireNonNull(new File(QNRandomSpawns.main.getDataFolder(), "mob").listFiles())) {
            mob.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(QNRandomSpawns.main.getDataFolder(), "timingMob").exists()) {
            QNRandomSpawns.main.saveResource("timingMob/xxx.yml", false);
        }
        timingMob.clear();
        for (File file : Objects.requireNonNull(new File(QNRandomSpawns.main.getDataFolder(), "timingMob").listFiles())) {
            timingMob.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(QNRandomSpawns.main.getDataFolder(), "config.yml").exists()) {
            QNRandomSpawns.main.saveResource("config.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(new File(QNRandomSpawns.main.getDataFolder(), "config.yml"));
        MobManager.load();
        TimingMobManager.load();
        DHManager.load();
    }
}
