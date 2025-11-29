package main.entities.planttypes;

import main.entities.Plant;

/**
 * Implements the fern plant type.
 */
public final class Fern extends Plant {
    private final double baseOxygenValue = 0;
    private final double blockProbabilityValue = 0.3;

    public Fern(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setBaseOxygen(baseOxygenValue);
        super.setBlockProbability(blockProbabilityValue);
    }
}
