package main.entities.animaltypes;

import main.entities.Animal;

/**
 * Implements the carnivore animal type.
 */
public final class Carnivores extends Animal {
    private final int probability = 30;

    public Carnivores(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
