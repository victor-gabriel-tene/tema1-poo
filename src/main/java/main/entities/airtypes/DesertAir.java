package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

/**
 * Implements the desert air type.
 */
@Getter
@Setter
public final class DesertAir extends Air {
    private double dustParticles;
    private final int desertMaxScore = 65;

    public DesertAir(final String type, final String name, final double mass,
                     final double humidity, final double temperature, final double oxygenLevel,
                     final double dustParticles) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.dustParticles = dustParticles;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(desertMaxScore);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        final double oxygenLevelQuotient = 2;
        final double temperatureQuotient = 0.3;
        final double dustParticlesQuotient = 0.2;

        double score = (super.getOxygenLevel() * oxygenLevelQuotient)
                - (dustParticles * dustParticlesQuotient)
                - (super.getTemperature() * temperatureQuotient);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "desertStorm";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(super.isStorm());
    }
}
