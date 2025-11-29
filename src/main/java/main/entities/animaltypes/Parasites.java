package main.entities.animaltypes;

import main.entities.Animal;

/**
 * Implements the parasite animal type.
 */
public final class Parasites extends Animal {
    private final int probability = 10;

    public Parasites(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
