package main.entities.planttypes;

import main.entities.Plant;

public class Moss extends Plant {
    public Moss(String name, double mass) {
        super(name, mass);
        super.setBaseOxygen(0.8);
        super.setBlockPossibility(0.4);
    }
}