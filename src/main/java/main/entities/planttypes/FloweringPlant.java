package main.entities.planttypes;

import main.entities.Plant;

public class FloweringPlant extends Plant {
    public FloweringPlant(String name, double mass) {
        super(name, mass);
        super.setBaseOxygen(6.0);
        super.setBlockPossibility(0.9);
    }
}
