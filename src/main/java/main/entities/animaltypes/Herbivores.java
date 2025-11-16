package main.entities.animaltypes;

import main.entities.Animal;

public class Herbivores extends Animal {
    private final int probability = 85;

    public Herbivores(String name, double mass) {
        super(name, mass);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}

