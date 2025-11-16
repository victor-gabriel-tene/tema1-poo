package main.entities.animaltypes;

import main.entities.Animal;

public class Detritivores extends Animal {
    private final int probability = 90;

    public Detritivores(String type, String name, double mass) {
        super(type, name, mass);
        super.setAttackProbability(Animal.computeAttackProbability(probability));
    }
}
