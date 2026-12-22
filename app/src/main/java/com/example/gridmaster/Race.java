package com.example.gridmaster;

import java.util.ArrayList;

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

    private void overtake(){
        //0.7*power + 0.3*tyres
        //50 + 1.5*(attack - defend)
    }
}
