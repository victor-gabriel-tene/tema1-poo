package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

/**
 * Implements the desert soil type.
 */
@Getter
@Setter
public final class DesertSoil extends Soil {
    private double salinity;

    public DesertSoil(final String type, final String name, final double mass,
                      final double nitrogen, final double waterRetention, final double soilpH,
                      final double organicMatter, final double salinity) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.salinity = salinity;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        final double nitrogenQuotient = 0.5;
        final double organicMatterQuotient = 0.3;
        final double salinityQuotient = 2;

        double score = (super.getNitrogen() * nitrogenQuotient)
                + (super.getWaterRetention() * organicMatterQuotient)
                - (salinity * salinityQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        return (MAX_VALUE_INT - super.getWaterRetention() + salinity) / MAX_VALUE_INT
                * MAX_VALUE_INT;
    }

    @Override
    public String getSpecificPropertyName() {
        return "salinity";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(salinity);
    }
}
