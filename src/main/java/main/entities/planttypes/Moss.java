package main.entities.planttypes;

import main.entities.Plant;

/**
 * Implements the moss plant type.
 */
public final class Moss extends Plant {
    private final double baseOxygenValue = 0.8;
    private final double blockProbabilityValue = 0.4;

    public Moss(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setBaseOxygen(baseOxygenValue);
        super.setBlockProbability(blockProbabilityValue);
    }
}
