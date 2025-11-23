package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class DesertSoil extends Soil {
    private double salinity;

    public DesertSoil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                     double organicMatter, double salinity) {
        super(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.salinity = salinity;

        super.setSoilQuality(computeSoilQuality());
        super.setBlockProbability(computeBlockProbability());
    }

    @Override
    public double computeSoilQuality() {
        double score = (super.getNitrogen() * 0.5) +
                (super.getWaterRetention() * 0.3) -
                (salinity * 2);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public double computeBlockProbability() {
        double score = (100 - super.getWaterRetention() + salinity) / 100 * 100;
        return Entity.roundScore(Entity.normalizeScore(score));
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
