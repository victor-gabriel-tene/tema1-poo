package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

/**
 * Implements the temperate air type.
 */
@Getter
@Setter
public final class TemperateAir extends Air {
    private double pollenLevel;
    private final int temperateMaxScore = 84;

    public TemperateAir(final String type, final String name, final double mass,
                        final double humidity, final double temperature, final double oxygenLevel,
                        final double pollenLevel) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.pollenLevel = pollenLevel;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(temperateMaxScore);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        final double oxygenLevelQuotient = 2;
        final double humidityQuotient = 0.7;
        final double pollenLevelQuotient = 0.1;

        double score = (super.getOxygenLevel() * oxygenLevelQuotient)
                + (super.getHumidity() * humidityQuotient)
                - (pollenLevel * pollenLevelQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "pollenLevel";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(pollenLevel);
    }
}
