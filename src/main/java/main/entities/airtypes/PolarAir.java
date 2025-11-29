package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

import static java.lang.Math.abs;

/**
 * Implements the polar air type.
 */
@Getter
@Setter
public final class PolarAir extends Air {
    private double iceCrystalConcentration;
    private final int polarMaxScore = 142;

    public PolarAir(final String type, final String name, final double mass, final double humidity,
                    final double temperature, final double oxygenLevel,
                    final double iceCrystalConcentration) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.iceCrystalConcentration = iceCrystalConcentration;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(polarMaxScore);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        final double oxygenLevelQuotient = 2;
        final double iceCrystalConcentrationQuotient = 0.05;

        double score = (super.getOxygenLevel() * oxygenLevelQuotient)
                + (MAX_VALUE_INT - abs(super.getTemperature()))
                - (iceCrystalConcentration * iceCrystalConcentrationQuotient);

        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "iceCrystalConcentration";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(iceCrystalConcentration);
    }
}
