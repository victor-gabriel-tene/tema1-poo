package main.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Implements the Plant entity.
 */
@Getter
@Setter
public abstract class Plant extends Entity {
    private enum MaturityLevel {
        YOUNG_LEVEL,
        MATURE_LEVEL,
        OLD_LEVEL,
        DEAD_LEVEL
    }

    private double baseOxygen;
    private double bonusOxygen;
    private double blockProbability;
    private MaturityLevel maturity;
    private double growthFactor = 0.0;

    private final double youngOxygen = 0.2;
    private final double matureOxygen = 0.7;
    private final double oldOxygen = 0.4;

    private static final double GROWTH_THRESHOLD = 1.0;
    public static final double PLANT_GROWTH_RATE = 0.2;

    public Plant(final String type, final String name, final double mass) {
        super(type, name, mass);
        this.bonusOxygen = youngOxygen;
        this.maturity = MaturityLevel.YOUNG_LEVEL;
    }

    /**
     * Checks whether the plant is dead.
     * @return true if the plant is dead, false otherwise.
     */
    public boolean isDead() {
        if (this.growthFactor >= GROWTH_THRESHOLD) {
            this.growthFactor = 0.0;
            maturity = MaturityLevel.values()[maturity.ordinal() + 1];

            if (maturity == MaturityLevel.MATURE_LEVEL) {
                this.bonusOxygen = matureOxygen;
            } else if (maturity == MaturityLevel.OLD_LEVEL) {
                this.bonusOxygen = oldOxygen;
            }
        }

        return maturity == MaturityLevel.DEAD_LEVEL;
    }

    /**
     * Implements the Plant -> Air interaction.
     * @param air the air that interacts with the plant
     */
    public void interactWith(final Air air) {
        double newOxygenLevel = air.getOxygenLevel() + baseOxygen + bonusOxygen;
        air.setOxygenLevel(Entity.roundScore(newOxygenLevel));
    }
}
