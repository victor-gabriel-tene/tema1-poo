package main.entities.planttypes;

import main.entities.Plant;

/**
 * Implements the algae plant type.
 */
public final class Algae extends Plant {
    private final double baseOxygenValue = 0.5;
    private final double blockProbabilityValue = 0.2;

    public Algae(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setBaseOxygen(baseOxygenValue);
        super.setBlockProbability(blockProbabilityValue);
    }
}
