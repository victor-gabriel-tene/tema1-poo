package main.entities.planttypes;

import main.entities.Plant;

public class FloweringPlant extends Plant {
    public FloweringPlant(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setBaseOxygen(6.0);
        super.setBlockProbability(0.9);
    }
}
