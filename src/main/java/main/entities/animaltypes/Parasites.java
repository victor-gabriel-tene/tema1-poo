package main.entities.animaltypes;

import main.entities.Animal;

public class Parasites extends Animal {
    private final int probability = 10;

    public Parasites(String name, double mass) {
        super(name, mass);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
