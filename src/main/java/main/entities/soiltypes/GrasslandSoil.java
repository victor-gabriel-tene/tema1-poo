package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

/**
 * Implements the grassland soil type.
 */
@Getter
@Setter
public final class GrasslandSoil extends Soil {
    private double rootDensity;

    public GrasslandSoil(final String type, final String name, final double mass,
                         final double nitrogen, final double waterRetention, final double soilpH,
                         final double organicMatter, final double rootDensity) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.rootDensity = rootDensity;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        final double nitrogenQuotient = 1.3;
        final double organicMatterQuotient = 1.5;
        final double rootDensityQuotient = 0.8;

        double score = (super.getNitrogen() * nitrogenQuotient)
                + (super.getOrganicMatter() * organicMatterQuotient)
                + (rootDensity * rootDensityQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        return ((50 - rootDensity) + super.getWaterRetention() * 0.5) / 75 * MAX_VALUE_INT;
    }

    @Override
    public String getSpecificPropertyName() {
        return "rootDensity";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(rootDensity);
    }
}
