package main.entities.animaltypes;

import main.entities.Animal;

public class Carnivores extends Animal {
    final int probability = 30;

    public Carnivores(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
