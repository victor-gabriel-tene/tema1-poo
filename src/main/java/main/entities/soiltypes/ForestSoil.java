package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

/**
 * Implements the forest soil type.
 */
@Getter
@Setter
public final class ForestSoil extends Soil {
    private double leafLitter;

    public ForestSoil(final String type, final String name, final double mass,
                      final double nitrogen, final double waterRetention, final double soilpH,
                      final double organicMatter, final double leafLitter) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.leafLitter = leafLitter;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        final double nitrogenQuotient = 1.2;
        final double organicMatterQuotient = 2;
        final double waterRetentionQuotient = 1.5;
        final double leafLitterQuotient = 0.3;

        double score = (super.getNitrogen() * nitrogenQuotient)
                + (super.getOrganicMatter() * organicMatterQuotient)
                + (super.getWaterRetention() * waterRetentionQuotient)
                + (leafLitter * leafLitterQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        return (super.getWaterRetention() * 0.6 + leafLitter * 0.4) / 80 * MAX_VALUE_INT;
    }

    @Override
    public String getSpecificPropertyName() {
        return "leafLitter";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(leafLitter);
    }
}
