package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

/**
 * Implements the tundra soil type.
 */
@Getter
@Setter
public final class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(final String type, final String name, final double mass,
                      final double nitrogen, final double waterRetention, final double soilpH,
                      final double organicMatter, final double permafrostDepth) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        final double nitrogenQuotient = 0.7;
        final double organicMatterQuotient = 0.5;
        final double permafrostDepthQuotient = 1.5;

        double score = (super.getNitrogen() * nitrogenQuotient)
                + (super.getOrganicMatter() * organicMatterQuotient)
                - (permafrostDepth * permafrostDepthQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        return (50 - permafrostDepth) / 50 * MAX_VALUE_INT;
    }

    @Override
    public String getSpecificPropertyName() {
        return "permafrostDepth";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(permafrostDepth);
    }
}
