package main.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Implements the Soil entity.
 */
@Getter
@Setter
public abstract class Soil extends Entity {
    private double nitrogen;
    private double waterRetention;
    private double soilpH;
    private double organicMatter;
    private double soilQuality;
    private double blockProbability;

    public Soil(final String type, final String name, final double mass, final double nitrogen,
                final double waterRetention, final double soilpH, final double organicMatter) {
        super(type, name, mass);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }

    /**
     * Computes the soil quality using a specific formula for each type.
     * @return the soil quality value
     */
    public abstract double computeSoilQuality();

    /**
     * Computes the soil block probability using a specific formula for each type.
     * @return the soil block probability
     */
    public abstract double computeBlockProbability();

    /**
     * Obtains the name of the specific property of each soil type.
     * @return the name of the property
     */
    public abstract String getSpecificPropertyName();

    /**
     * Obtains the value of the specific property of each soil type.
     * @return the value of the property
     */
    public abstract String getSpecificPropertyValue();

    /**
     * Implements the Soil -> Plant interaction.
     * @param plant the plant that interacts with the soil
     */
    public void interactWith(final Plant plant) {
        double score = plant.getGrowthFactor() + Plant.PLANT_GROWTH_RATE;
        plant.setGrowthFactor(Entity.roundScore(score));
    }
}
