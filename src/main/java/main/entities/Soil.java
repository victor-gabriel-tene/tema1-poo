package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Soil extends Entity {
    private double nitrogen;
    private double waterRetention;
    private double soilpH;
    private double organicMatter;
    private double soilQuality;
    private double blockProbability;

    public Soil(String type, String name, double mass, double nitrogen, double waterRetention, double soilpH,
                double organicMatter) {
        super(type, name, mass);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }

    public abstract double computeSoilQuality();
    public abstract double computeBlockProbability();
    public abstract String getSpecificPropertyName();
    public abstract String getSpecificPropertyValue();

    public void interactWith(Plant plant) {
        double score = plant.getGrowthFactor() + 0.2;
        plant.setGrowthFactor(Entity.roundScore(Entity.normalizeScore(score)));
    }
}
