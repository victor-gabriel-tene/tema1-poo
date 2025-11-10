package main.entities.planttypes;

import main.entities.Plant;

public class Moss extends Plant {
    public Moss(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setBaseOxygen(0.8);
        super.setBlockPossibility(0.4);
    }
}