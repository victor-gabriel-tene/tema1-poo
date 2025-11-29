package main.entities.planttypes;

import main.entities.Plant;

/**
 * Implements the gymnosperms plant type.
 */
public final class GymnospermsPlant extends Plant {
    private final double baseOxygenValue = 0;
    private final double blockProbabilityValue = 0.6;

    public GymnospermsPlant(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setBaseOxygen(baseOxygenValue);
        super.setBlockProbability(blockProbabilityValue);
    }
}
