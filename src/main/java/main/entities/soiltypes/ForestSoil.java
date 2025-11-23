package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class ForestSoil extends Soil {
    private double leafLitter;

    public ForestSoil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                      double organicMatter, double leafLitter) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.leafLitter = leafLitter;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        double score = (super.getNitrogen() * 1.2) +
                (super.getOrganicMatter() * 2) +
                (super.getWaterRetention() * 1.5) +
                (leafLitter * 0.3);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        double score = (super.getWaterRetention() * 0.6 + leafLitter * 0.4) / 80 * 100;
        return Entity.roundScore(Entity.normalizeScore(score));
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
