package org.quen.qnrandomspawns.object;

import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;

import java.util.List;
import java.util.Map;

public class TimingMobObject {
    private String key;
    private String mobs;
    private AbstractLocation location;
    private Map<Integer, String> week;
    private int amount;
    private Map<Integer, List<String>> commands;

    public TimingMobObject(String key, String mobs, AbstractLocation location, Map<Integer, String> week, int amount, Map<Integer, List<String>> commands) {
        this.key = key;
        this.mobs = mobs;
        this.location = location;
        this.week = week;
        this.amount = amount;
        this.commands = commands;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public void setMobs(String mobs) {
        this.mobs = mobs;
    }

    public String getMobs() {
        return mobs;
    }

    public void setLocation(AbstractLocation location) {
        this.location = location;
    }

    public AbstractLocation getLocation() {
        return location;
    }

    public void setWeek(Map<Integer, String> week) {
        this.week = week;
    }

    public Map<Integer, String> getWeek() {
        return week;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setCommands(Map<Integer, List<String>> commands) {
        this.commands = commands;
    }

    public Map<Integer, List<String>> getCommands() {
        return commands;
    }
}
