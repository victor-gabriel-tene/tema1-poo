package main.entities.planttypes;

import main.entities.Plant;

public class Fern extends Plant {
    public Fern(String type, String name, double mass) {
        super(type, name, mass);
        super.setBaseOxygen(0);
        super.setBlockProbability(0.3);
    }
}
