package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Plant extends Entity {
    private double baseOxygen;
    private double bonusOxygen;
    private double blockPossibility;
    private int maturity;
    private double growthFactor = 0.0;

    private final int youngLevel = 1;
    private final int matureLevel = 2;
    private final int oldLevel = 3;
    private final int deadLevel = 4;

    private final double youngOxygen = 0.2;
    private final double matureOxygen = 0.7;
    private final double oldOxygen = 0.4;

    private final double growthThreshold = 1.0;

    public Plant(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        this.bonusOxygen = youngOxygen;
        this.maturity = youngLevel;
    }

    public boolean grow() {
        if (this.growthFactor > growthThreshold) {
            maturity++;

            if (maturity == matureLevel) {
                this.bonusOxygen = matureOxygen;
            } else if (maturity == oldLevel) {
                this.bonusOxygen = oldOxygen;
            }

            return maturity == deadLevel;
        }
        return false;
    }

    public double getOxygenLevel() {
        return baseOxygen + bonusOxygen;
    }
}
