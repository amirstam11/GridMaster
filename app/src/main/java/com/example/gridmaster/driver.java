package com.example.gridmaster;

import kotlinx.coroutines.channels.ActorKt;

public class driver {
    private String name;
    private int overTakeing;
    private int defending;
    private int qualifying;
    private int raceStart;
    private int tyreManagement;
    private double timeGap;

    public driver(String name, int overTakeing, int defending, int qualifying, int raceStart, int tyreManagement, double timeGap){
        this.name = name;
        this.overTakeing = overTakeing;
        this.defending = defending;
        this.qualifying = qualifying;
        this.raceStart = raceStart;
        this.tyreManagement = tyreManagement;
        this.timeGap = timeGap;
    }
}
