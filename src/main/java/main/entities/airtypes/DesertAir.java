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

        super.setAirQuality((oxygenLevel * 2) - (dustParticles * 0.2) - (temperature * 0.3));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(65);

        super.setToxicityAQ(Entity.roundScore(Entity.normalizeScore(super.computeToxicity())));
    }

    @Override
    public void storm(double stormValue) {
        boolean isStorm = (stormValue != 0);
        super.setAirQuality(super.getAirQuality() - (isStorm ? 30 : 0));
    }

    @Override
    public String getSpecificPropertyName() {
        return "dustParticles";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(dustParticles);
    }
}
