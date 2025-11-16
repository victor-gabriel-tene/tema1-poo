package main.entities;

import lombok.Getter;
import lombok.Setter;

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

    private final double YOUNG_OXYGEN = 0.2;
    private final double MATURE_OXYGEN = 0.7;
    private final double OLD_OXYGEN = 0.4;

    private final double GROWTH_THRESHOLD = 1.0;

    public Plant(String type, String name, double mass) {
        super(type, name, mass);
        this.bonusOxygen = YOUNG_OXYGEN;
        this.maturity = MaturityLevel.YOUNG_LEVEL;
    }

    public boolean grow() {
        if (this.maturity == MaturityLevel.DEAD_LEVEL) {
            return true;
        }

        if (this.growthFactor > GROWTH_THRESHOLD) {
            maturity = MaturityLevel.values()[maturity.ordinal() + 1];

            if (maturity == MaturityLevel.MATURE_LEVEL) {
                this.bonusOxygen = MATURE_OXYGEN;
            } else if (maturity == MaturityLevel.OLD_LEVEL) {
                this.bonusOxygen = OLD_OXYGEN;
            }

            return maturity == MaturityLevel.DEAD_LEVEL;
        }

        return false;
    }

    public double getOxygenLevel() {
        if (maturity == MaturityLevel.DEAD_LEVEL) {
            return 0.0;
        }

        return baseOxygen + bonusOxygen;
    }
}
