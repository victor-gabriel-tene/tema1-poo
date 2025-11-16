package main.entities.animaltypes;

import main.entities.Animal;

public class Omnivores extends Animal {
    private final int probability = 60;

    public Omnivores(String type, String name, double mass) {
        super(type, name, mass);
        super.setAttackProbability(Animal.computeAttackProbability(probability));
    }
}
