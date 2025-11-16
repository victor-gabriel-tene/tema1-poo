package main.entities.planttypes;

import main.entities.Plant;

public class FloweringPlant extends Plant {
    public FloweringPlant(String type, String name, double mass) {
        super(type, name, mass);
        super.setBaseOxygen(6.0);
        super.setBlockProbability(0.9);
    }
}
