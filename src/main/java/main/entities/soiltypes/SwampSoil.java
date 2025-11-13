package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class SwampSoil extends Soil {
    private double waterLogging;

    public SwampSoil(String name, double mass, int x, int y, double nitrogen, double waterRetention, double soilpH,
                      double organicMatter, double waterLogging) {
        super(name, mass, x, y, nitrogen, waterRetention, soilpH, organicMatter);
        this.waterLogging = waterLogging;

        super.setSoilQuality((nitrogen * 1.1) + (organicMatter * 2.2) - (waterLogging * 5));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability(waterLogging * 10);
    }
}
