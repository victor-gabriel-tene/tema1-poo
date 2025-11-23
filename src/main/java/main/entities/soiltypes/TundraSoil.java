package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                         double organicMatter, double permafrostDepth) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        double score = (super.getNitrogen() * 0.7) +
                (super.getOrganicMatter() * 0.5) -
                (permafrostDepth * 1.5);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        double score = (50 - permafrostDepth) / 50 * 100;
        return Entity.roundScore(Entity.normalizeScore(score));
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
