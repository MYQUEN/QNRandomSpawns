package org.quen.qnrandomspawns.object;

import io.lumine.xikage.mythicmobs.adapters.AbstractLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MobObject {
    private String key;
    private String mobs;
    private AbstractLocation location;
    private List<UUID> entityExists;
    private int range;
    private int pullBackRange;
    private int amount;
    private int cooling;
    private int coolingMax;
    private int warmup;
    private int warmupMax;

    public MobObject(String key, String mobs, AbstractLocation location, int range, int pullBackRange, int amount, int coolingMax, int warmupMax) {
        this.key = key;
        this.mobs = mobs;
        this.location = location;
        this.entityExists = new ArrayList<>();
        this.range = range;
        this.pullBackRange = pullBackRange;
        this.amount = amount;
        this.cooling = 0;
        this.coolingMax = coolingMax;
        this.warmup = 0;
        this.warmupMax = warmupMax;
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

    public void setEntityExists(List<UUID> entityExists) {
        this.entityExists = entityExists;
    }

    public List<UUID> getEntityExists() {
        return entityExists;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public int getRange() {
        return range;
    }

    public void setPullBackRange(int pullBackRange) {
        this.pullBackRange = pullBackRange;
    }

    public int getPullBackRange() {
        return pullBackRange;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setCooling(int cooling) {
        this.cooling = cooling;
    }

    public int getCooling() {
        return cooling;
    }

    public void setCoolingMax(int coolingMax) {
        this.coolingMax = coolingMax;
    }

    public int getCoolingMax() {
        return coolingMax;
    }

    public void setWarmup(int warmup) {
        this.warmup = warmup;
    }

    public int getWarmup() {
        return warmup;
    }

    public void setWarmupMax(int warmupMax) {
        this.warmupMax = warmupMax;
    }

    public int getWarmupMax() {
        return warmupMax;
    }
}
