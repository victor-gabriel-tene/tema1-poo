package main.entities.planttypes;

import main.entities.Plant;

public class GymnospermsPlant extends Plant {
    public GymnospermsPlant(String type, String name, double mass) {
        super(type, name, mass);
        super.setBaseOxygen(0);
        super.setBlockProbability(0.6);
    }
}
