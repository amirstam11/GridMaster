package com.example.gridmaster;

import kotlinx.coroutines.channels.ActorKt;

public class Driver {
    private String name;
    private int series;
    private int overTakeing;
    private int defending;
    private int qualifying;
    private int raceStart;
    private int tireManagement;
    private double timeGap;
    private boolean isUser;
    private int firstSecond;

    public Driver(String name, int series, int overTakeing, int defending, int qualifying, int raceStart, int tireManagement, boolean isUser, int firstSecond){
        this.name = name;
        this.series = series;
        this.overTakeing = overTakeing;
        this.defending = defending;
        this.qualifying = qualifying;
        this.raceStart = raceStart;
        this.tireManagement = tireManagement;
        this.timeGap = 0;
        this.isUser = isUser;
        if (this.isUser){
            this.firstSecond = firstSecond;
        } else {
            this.firstSecond = 0;
        }
    }

    public String getName() {
        return name;
    }
    public int getOverTakeing(){return overTakeing;}
    public int getDefending(){return defending;}
}
