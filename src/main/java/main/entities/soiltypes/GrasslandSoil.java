package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class GrasslandSoil extends Soil {
    private double rootDensity;

    public GrasslandSoil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                      double organicMatter, double rootDensity) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.rootDensity = rootDensity;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        double score = (super.getNitrogen() * 1.3) +
                (super.getOrganicMatter() * 1.5) +
                (rootDensity * 0.8);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        double score = ((50 - rootDensity) + super.getWaterRetention() * 0.5) / 75 * 100;
        return Entity.roundScore(Entity.normalizeScore(score));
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
