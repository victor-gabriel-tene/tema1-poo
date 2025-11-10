package main.entities.animaltypes;

import main.entities.Animal;

public class Omnivores extends Animal {
    final int probability = 60;

    public Omnivores(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
