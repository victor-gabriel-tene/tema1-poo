package main.entities.planttypes;

import main.entities.Plant;

public class Moss extends Plant {
    public Moss(String type, String name, double mass) {
        super(type, name, mass);
        super.setBaseOxygen(0.8);
        super.setBlockProbability(0.4);
    }
}