package org.quen.randomspawns;

import org.bukkit.configuration.file.YamlConfiguration;
import org.quen.randomspawns.manager.DHManager;
import org.quen.randomspawns.manager.MobManager;
import org.quen.randomspawns.manager.TimingMobManager;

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
        if (!new File(RandomSpawns.main.getDataFolder(), "introduced").exists()) {
            RandomSpawns.main.saveResource("introduced/xxx.yml", false);
        }
        introduced.clear();
        for (File file : Objects.requireNonNull(new File(RandomSpawns.main.getDataFolder(), "introduced").listFiles())) {
            introduced.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(RandomSpawns.main.getDataFolder(), "mob").exists()) {
            RandomSpawns.main.saveResource("mob/xxx.yml", false);
        }
        mob.clear();
        for (File file : Objects.requireNonNull(new File(RandomSpawns.main.getDataFolder(), "mob").listFiles())) {
            mob.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(RandomSpawns.main.getDataFolder(), "timingMob").exists()) {
            RandomSpawns.main.saveResource("timingMob/xxx.yml", false);
        }
        timingMob.clear();
        for (File file : Objects.requireNonNull(new File(RandomSpawns.main.getDataFolder(), "timingMob").listFiles())) {
            timingMob.add(YamlConfiguration.loadConfiguration(file));
        }

        if (!new File(RandomSpawns.main.getDataFolder(), "config.yml").exists()) {
            RandomSpawns.main.saveResource("config.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(new File(RandomSpawns.main.getDataFolder(), "config.yml"));
        MobManager.load();
        TimingMobManager.load();
        DHManager.load();
    }
}
