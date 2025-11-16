package main.entities.animaltypes;

import main.entities.Animal;

public class Detritivores extends Animal {
    private final int probability = 90;

    public Detritivores(String name, double mass) {
        super(name, mass);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
