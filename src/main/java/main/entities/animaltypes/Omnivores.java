package main.entities.animaltypes;

import main.entities.Animal;

/**
 * Implements the omnivore animal type.
 */
public final class Omnivores extends Animal {
    private final int probability = 60;

    public Omnivores(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
