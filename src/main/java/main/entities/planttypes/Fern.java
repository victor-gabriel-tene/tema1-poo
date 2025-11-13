package main.entities.planttypes;

import main.entities.Plant;

public class Fern extends Plant {
    public Fern(String name, double mass) {
        super(name, mass);
        super.setBaseOxygen(0);
        super.setBlockProbability(0.3);
    }
}
