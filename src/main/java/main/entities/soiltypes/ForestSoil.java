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

        super.setSoilQuality((nitrogen * 1.2) + (organicMatter * 2) + (waterRetention * 1.5) + (leafLitter * 0.3));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability((waterRetention * 0.6 + leafLitter * 0.4) / 80 * 100);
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
