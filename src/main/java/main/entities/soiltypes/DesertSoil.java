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

        super.setSoilQuality((nitrogen * 0.5) + (waterRetention * 0.3) - (salinity * 2));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability((100 - waterRetention + salinity) / 100 * 100);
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
