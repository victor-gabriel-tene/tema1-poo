package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

/**
 * Implements the mountain air type.
 */
@Getter
@Setter
public final class MontainAir extends Air {
    private double altitude;
    private final int mountainMaxScore = 78;

    public MontainAir(final String type, final String name, final double mass,
                      final double humidity, final double temperature, final double oxygenLevel,
                      final double altitude) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.altitude = altitude;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(mountainMaxScore);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        final double altitudeQuotient = 0.5;
        final double altitudeDivider = 1000;
        final double oxygenFactorQuotient = 2;
        final double humidityQuotient = 0.6;

        double oxygenFactor = super.getOxygenLevel()
                - (altitude / altitudeDivider * altitudeQuotient);
        double score = (oxygenFactor * oxygenFactorQuotient)
                + (super.getHumidity() * humidityQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "altitude";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(altitude);
    }
}
