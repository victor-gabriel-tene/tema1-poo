package main.entities.animaltypes;

import main.entities.Animal;

public class Detritivores extends Animal {
    final int probability = 90;

    public Detritivores(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        super.setAttackPossibility((100 - probability) / 10.0);
    }
}
