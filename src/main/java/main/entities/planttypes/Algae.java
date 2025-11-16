package main.entities.planttypes;

import main.entities.Plant;

public class Algae extends Plant {
    public Algae(String type, String name, double mass) {
        super(type, name, mass);
        super.setBaseOxygen(0.5);
        super.setBlockProbability(0.2);
    }
}
