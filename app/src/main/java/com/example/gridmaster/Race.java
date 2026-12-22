package com.example.gridmaster;

import java.util.ArrayList;

public class Race {
    private ArrayList<Driver> grid;

    public Race(ArrayList<Driver> grid){
        this.grid = grid;
    }

    public ArrayList<Driver> getGrid(){return this.grid;}

    private void overtake(){
        //0.7*power + 0.3*tyres
        //50 + 1.5*(attack - defend)
    }
}
