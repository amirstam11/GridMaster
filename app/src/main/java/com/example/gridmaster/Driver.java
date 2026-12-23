package com.example.gridmaster;

import kotlinx.coroutines.channels.ActorKt;

public class Driver {
    private String name;
    private int series;
    private int overTakeing;
    private int defending;
    private int qualifying;
    private int raceStart;
    private int tyreManagement;
    private double timeGap;

    public Driver(String name, int series, int overTakeing, int defending, int qualifying, int raceStart, int tyreManagement){
        this.name = name;
        this.series = series;
        this.overTakeing = overTakeing;
        this.defending = defending;
        this.qualifying = qualifying;
        this.raceStart = raceStart;
        this.tyreManagement = tyreManagement;
        this.timeGap = 0;
    }

    public String getName() {
        return name;
    }
    public int getOverTakeing(){return overTakeing;}
    public int getDefending(){return defending;}
}
