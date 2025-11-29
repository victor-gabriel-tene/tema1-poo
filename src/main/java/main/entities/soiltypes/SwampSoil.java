package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

/**
 * Implements the swamp soil type.
 */
@Getter
@Setter
public final class SwampSoil extends Soil {
    private double waterLogging;

    public SwampSoil(final String type, final String name, final double mass,
                     final double nitrogen, final double waterRetention, final double soilpH,
                     final double organicMatter, final double waterLogging) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.waterLogging = waterLogging;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        final double nitrogenQuotient = 1.1;
        final double organicMatterQuotient = 2.2;
        final double waterLoggingQuotient = 5;

        double score = (super.getNitrogen() * nitrogenQuotient)
                + (super.getOrganicMatter() * organicMatterQuotient)
                - (waterLogging * waterLoggingQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        return waterLogging * 10;
    }

    @Override
    public String getSpecificPropertyName() {
        return "waterLogging";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(waterLogging);
    }
}
