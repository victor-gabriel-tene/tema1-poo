package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

/**
 * Implements the tropical air type.
 */
@Getter
@Setter
public final class TropicalAir extends Air {
    private double co2Level;
    private final int tropicalMaxScore = 82;

    public TropicalAir(final String type, final String name, final double mass,
                       final double humidity, final double temperature, final double oxygenLevel,
                       final double co2Level) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(tropicalMaxScore);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        final double oxygenLevelQuotient = 2;
        final double humidityQuotient = 0.5;
        final double co2LevelQuotient = 0.01;

        double score = (super.getOxygenLevel() * oxygenLevelQuotient)
                + (super.getHumidity() * humidityQuotient)
                - (co2Level * co2LevelQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "co2Level";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(Entity.roundScore(co2Level));
    }
}
