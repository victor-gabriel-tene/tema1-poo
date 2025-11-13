package main.entities.planttypes;

import main.entities.Plant;

public class Algae extends Plant {
    public Algae(String name, double mass) {
        super(name, mass);
        super.setBaseOxygen(0.5);
        super.setBlockProbability(0.2);
    }
}
