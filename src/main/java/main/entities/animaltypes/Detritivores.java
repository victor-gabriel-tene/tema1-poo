package main.entities.animaltypes;

import main.entities.Animal;

/**
 * Implements the detritivores animal type.
 */
public final class Detritivores extends Animal {
    private final int probability = 90;

    public Detritivores(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setAttackProbability(computeAttackProbability(probability));
    }
}
