package main.entities;

import lombok.Getter;
import lombok.Setter;

import static java.lang.Math.abs;

@Getter
@Setter
public class Water extends Entity {
    private double salinity;
    private double pH;
    private double purity;
    private double turbidity;
    private double contaminantIndex;
    private boolean isFrozen;

    private double waterQuality;

    public Water(String type, String name, double mass, double salinity, double pH, double purity,
                 double turbidity, double contaminantIndex, boolean isFrozen) {
        super(type, name, mass);
        this.salinity = salinity;
        this.pH = pH;
        this.purity = purity;
        this.turbidity = turbidity;
        this.contaminantIndex = contaminantIndex;
        this.isFrozen = isFrozen;
        this.waterQuality = computeWaterQuality();
    }

    public double computeWaterQuality() {
        double purityScore = purity / 100;
        double pHScore = 1 - abs(pH - 7.5) / 7.5;
        double salinityScore = 1 - (salinity / 350);
        double turbidityScore = 1 - (turbidity / 100);
        double contaminantScore = 1 - (contaminantIndex / 100);
        int frozenScore = isFrozen ? 0 : 1;

        this.waterQuality = (0.3 * purityScore
                + 0.2 * pHScore
                + 0.15 * salinityScore
                + 0.1 * turbidityScore
                + 0.15 * contaminantScore
                + 0.2 * frozenScore) * 100;

        return waterQuality;
    }

    public void interactWith(Air air) {
        double score = air.getHumidity() + 0.1;
        air.setHumidity(Entity.roundScore(Entity.normalizeScore(score)));
    }

    public void interactWith(Soil soil) {
        double score = soil.getWaterRetention() + 0.1;
        soil.setWaterRetention(Entity.roundScore(Entity.normalizeScore(score)));
    }

    public void interactWith(Plant plant) {
        double score = plant.getGrowthFactor() + 0.2;
        plant.setGrowthFactor(Entity.roundScore(Entity.normalizeScore(score)));
    }
}
