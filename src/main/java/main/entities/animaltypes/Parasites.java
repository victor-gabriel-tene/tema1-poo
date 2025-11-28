package main.entities.animaltypes;

import main.entities.Animal;

public class Parasites extends Animal {
    private final int probability = 10;

    public Parasites(String type, String name, double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
