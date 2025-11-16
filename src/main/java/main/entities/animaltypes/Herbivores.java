package main.entities.animaltypes;

import main.entities.Animal;

public class Herbivores extends Animal {
    private final int probability = 85;

    public Herbivores(String type, String name, double mass) {
        super(type, name, mass);
        super.setAttackProbability(Animal.computeAttackProbability(probability));
    }
}

