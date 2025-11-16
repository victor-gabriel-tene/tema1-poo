package main.entities.soiltypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Entity;
import main.entities.Soil;

@Getter
@Setter
public class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(String name, double mass, double nitrogen, double waterRetention, double soilpH,
                         double organicMatter, double permafrostDepth) {
        super(name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;

        super.setSoilQuality((nitrogen * 0.7) + (organicMatter * 0.5) - (permafrostDepth * 1.5));
        super.setSoilQuality(Entity.roundScore(Entity.normalizeScore(super.getSoilQuality())));

        super.setBlockProbability((50 - permafrostDepth) / 50 * 100);
    }

    @Override
    public String getSpecificProperty() {
        return String.valueOf(permafrostDepth);
    }
}
