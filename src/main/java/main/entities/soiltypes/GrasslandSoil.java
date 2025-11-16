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

        super.setSoilQuality((nitrogen * 1.3) + (organicMatter * 1.5) + (rootDensity * 0.8));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability(((50 - rootDensity) + waterRetention * 0.5) / 75 * 100);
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
