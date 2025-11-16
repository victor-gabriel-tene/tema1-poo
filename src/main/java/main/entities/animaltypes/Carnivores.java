package main.entities.animaltypes;

import main.entities.Animal;

public class Carnivores extends Animal {
    private final int probability = 30;

    public Carnivores(String type, String name, double mass) {
        super(type, name, mass);
        super.setAttackProbability(Animal.computeAttackProbability(probability));
    }
}
