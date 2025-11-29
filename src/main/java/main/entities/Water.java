package main.entities;

import lombok.Getter;
import lombok.Setter;

import static java.lang.Math.abs;

/**
 * Implements the Water entity.
 */
@Getter
@Setter
public final class Water extends Entity {
    private double salinity;
    private double pH;
    private double purity;
    private double turbidity;
    private double contaminantIndex;
    private boolean isFrozen;

    private double waterQuality;

    public Water(final String type, final String name, final double mass, final double salinity,
                 final double pH, final double purity, final double turbidity,
                 final double contaminantIndex, final boolean isFrozen) {
        super(type, name, mass);
        this.salinity = salinity;
        this.pH = pH;
        this.purity = purity;
        this.turbidity = turbidity;
        this.contaminantIndex = contaminantIndex;
        this.isFrozen = isFrozen;
        this.waterQuality = computeWaterQuality();
    }

    /**
     * Computes the water quality using the following formula.
     * @return the water quality value
     */
    public double computeWaterQuality() {
        double purityScore = purity / MAX_VALUE_INT;
        double pHScore = 1 - abs(pH - 7.5) / 7.5;
        double salinityScore = 1 - (salinity / 350);
        double turbidityScore = 1 - (turbidity / MAX_VALUE_INT);
        double contaminantScore = 1 - (contaminantIndex / MAX_VALUE_INT);
        int frozenScore = isFrozen ? 0 : 1;

        final double purityQuotient = 0.3;
        final double phQuotient = 0.2;
        final double salinityQuotient = 0.15;
        final double turbidityQuotient = 0.1;
        final double contaminantQuotient = 0.15;
        final double frozenQuotient = 0.2;

        this.waterQuality = (purityQuotient * purityScore
                + phQuotient * pHScore
                + salinityQuotient * salinityScore
                + turbidityQuotient * turbidityScore
                + contaminantQuotient * contaminantScore
                + frozenQuotient * frozenScore) * MAX_VALUE_INT;

        return waterQuality;
    }

    /**
     * Implements the Water -> Air interaction.
     * @param air the air that interacts with the water
     */
    public void interactWith(final Air air) {
        final double humidityModifier = 0.1;
        double score = air.getHumidity() + humidityModifier;
        air.setHumidity(Entity.roundScore(score));
    }

    /**
     * Implements the Water -> Soil interaction.
     * @param soil the soil that interacts with the water
     */
    public void interactWith(final Soil soil) {
        final double waterRetentionModifier = 0.1;
        double score = soil.getWaterRetention() + waterRetentionModifier;
        soil.setWaterRetention(Entity.roundScore(score));
    }

    /**
     * Implements the Water -> Plant interaction.
     * @param plant the plant that interacts with the water
     */
    public void interactWith(final Plant plant) {
        double score = plant.getGrowthFactor() + Plant.PLANT_GROWTH_RATE;
        plant.setGrowthFactor(Entity.roundScore(score));
    }
}
