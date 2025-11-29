package main.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Implements the Air entity.
 */
@Getter
@Setter
public abstract class Air extends Entity {
    private double humidity;
    private double temperature;
    private double oxygenLevel;
    private double airQuality;
    private double toxicityAQ;
    private double maxScore;
    private boolean storm;

    public Air(final String type, final String name, final double mass, final double humidity,
               final double temperature, final double oxygenLevel) {
        super(type, name, mass);

        this.humidity = humidity;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
    }

    /**
     * Computes the air quality using a specific formula for each type.
     * @return the air quality value
     */
    public abstract double computeAirQuality();

    /**
     * Computes the toxicity level of the current Air entity.
     * @return the toxicity level
     */
    public double computeToxicity() {
        double score = MAX_VALUE_INT * (1 - this.airQuality / this.maxScore);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    /**
     * Checks whether the air is toxic or not.
     * @return true if the air is toxic, false otherwise
     */
    public boolean isToxic() {
        final double toxicityQuotient = 0.8;
        return toxicityAQ > (toxicityQuotient * maxScore);
    }


    /**
     * Obtains the name of the specific property of each air type.
     * @return the name of the property
     */
    public abstract String getSpecificPropertyName();

    /**
     * Obtains the value of the specific property of each air type.
     * @return the value of the property
     */
    public abstract String getSpecificPropertyValue();

    /**
     * Implements the Air -> Animal interaction.
     * @param animal the animal that interacts with the air
     */
    public void interactWith(final Animal animal) {
        if (this.isToxic()) {
            animal.setState("sick");
        }
    }
}
