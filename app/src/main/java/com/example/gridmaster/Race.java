package com.example.gridmaster;

import android.util.Log;

import java.util.ArrayList;

import kotlin.random.Random;

public class Race {
    private ArrayList<Driver> grid;
    private Track track;
    private int laps;

    public Race(ArrayList<Driver> grid, Track track, int laps){
        this.grid = grid;
        this.track = track;
        this.laps = laps;
    }

    public ArrayList<Driver> getGrid(){return this.grid;}
    public int getLaps(){return this.laps;}
    public Track getTrack(){return this.track;}

    public void overtake(int i){
        //0.7*power + 0.3*tires
        //50 + 1.5*(attack - defend)

        int tires = 70;
        double attackPower = (this.grid.get(i).getOverTakeing())*0.7 + tires*0.3;
        double defendPower = (this.grid.get(i-1).getDefending())*0.7 + tires*0.3;
        double chance = 50 + 1.5*(attackPower-defendPower);

        int random = (int)(Math.random()*101);
        if (random <= chance){
            Driver attacker = this.grid.get(i);
            Driver defender = this.grid.get(i-1);

            this.grid.set(i, defender);
            this.grid.set(i-1, attacker);
        }
        Log.i("overTakingChance", "the chance: " + chance + "     the random is: " + random);
    }
}
