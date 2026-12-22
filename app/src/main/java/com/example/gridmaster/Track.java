package com.example.gridmaster;

public class Track {
    private String name;
    private int parts;

    public Track(String name, int parts){
        this.name = name;
        this.parts = parts;
    }

    public int getParts(){return this.parts;}
}
