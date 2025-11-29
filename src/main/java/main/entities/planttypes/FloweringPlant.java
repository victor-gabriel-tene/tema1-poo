package main.entities.planttypes;

import main.entities.Plant;

/**
 * Implements the flowering plant type.
 */
public final class FloweringPlant extends Plant {
    private final double baseOxygenValue = 6.0;
    private final double blockProbabilityValue = 0.9;

    public FloweringPlant(final String type, final String name, final double mass) {
        super(type, name, mass);
        super.setBaseOxygen(baseOxygenValue);
        super.setBlockProbability(blockProbabilityValue);
    }
}
