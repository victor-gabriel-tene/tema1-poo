package main.entities.animaltypes;

import main.entities.Animal;

public class Herbivores extends Animal {
    final int probability = 85;

    public Herbivores(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}

