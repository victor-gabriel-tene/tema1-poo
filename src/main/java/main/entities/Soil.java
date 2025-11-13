package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Soil extends Entity {
    private double nitrogen;
    private double waterRetention;
    private double soilpH;
    private double organicMatter;
    private double soilQuality;
    private double blockProbability;

    public Soil(String name, double mass, int x, int y, double nitrogen, double waterRetention, double soilpH,
                double organicMatter) {
        super(name, mass, x, y);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }
}
