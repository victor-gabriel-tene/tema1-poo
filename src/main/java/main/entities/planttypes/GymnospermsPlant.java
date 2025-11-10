package main.entities.planttypes;

import main.entities.Plant;

public class GymnospermsPlant extends Plant {
    public GymnospermsPlant(String name, double mass) {
        super(name, mass);
        super.setBaseOxygen(0);
        super.setBlockPossibility(0.6);
    }
}
