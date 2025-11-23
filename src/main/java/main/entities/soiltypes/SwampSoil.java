package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class SwampSoil extends Soil {
    private double waterLogging;

    public SwampSoil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                      double organicMatter, double waterLogging) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.waterLogging = waterLogging;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        double score = (super.getNitrogen() * 1.1) +
                (super.getOrganicMatter() * 2.2) -
                (waterLogging * 5);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        double score = waterLogging * 10;
        return Entity.roundScore(Entity.normalizeScore(score));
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
