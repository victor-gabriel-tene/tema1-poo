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

        super.setSoilQuality((nitrogen * 1.1) + (organicMatter * 2.2) - (waterLogging * 5));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability(waterLogging * 10);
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
