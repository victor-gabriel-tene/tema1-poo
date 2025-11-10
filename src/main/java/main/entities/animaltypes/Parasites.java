package main.entities.animaltypes;

import main.entities.Animal;

public class Parasites extends Animal {
    final int probability = 10;

    public Parasites(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
