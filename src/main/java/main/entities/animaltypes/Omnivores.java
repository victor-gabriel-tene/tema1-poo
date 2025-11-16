package main.entities.animaltypes;

import main.entities.Animal;

public class Omnivores extends Animal {
    private final int probability = 60;

    public Omnivores(String name, double mass) {
        super(name, mass);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
