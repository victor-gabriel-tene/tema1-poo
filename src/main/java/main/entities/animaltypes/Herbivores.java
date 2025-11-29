package main.entities.animaltypes;

import main.entities.Animal;

/**
 * Implements the herbivore animal type.
 */
public final class Herbivores extends Animal {
    private final int probability = 85;

    public Herbivores(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
