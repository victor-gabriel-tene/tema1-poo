package main.entities.planttypes;

import main.entities.Plant;

public class Algae extends Plant {
    public Algae(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setBaseOxygen(0.5);
        super.setBlockPossibility(0.2);
    }
}
