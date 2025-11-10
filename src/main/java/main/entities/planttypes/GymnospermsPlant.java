package main.entities.planttypes;

import main.entities.Plant;

public class GymnospermsPlant extends Plant {
    public GymnospermsPlant(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setBaseOxygen(0);
        super.setBlockPossibility(0.6);
    }
}
