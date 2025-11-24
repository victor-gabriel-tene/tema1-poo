package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class DesertAir extends Air {
    private double dustParticles;

    public DesertAir(String type, String name, double mass, double humidity, double temperature, double oxygenLevel,
                     double dustParticles) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.dustParticles = dustParticles;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(65);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        double score = (super.getOxygenLevel() * 2) - (dustParticles * 0.2) - (super.getTemperature() * 0.3);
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
