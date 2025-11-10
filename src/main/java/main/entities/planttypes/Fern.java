package main.entities.planttypes;

import main.entities.Plant;

public class Fern extends Plant {
    public Fern(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setBaseOxygen(0);
        super.setBlockPossibility(0.3);
    }
}
