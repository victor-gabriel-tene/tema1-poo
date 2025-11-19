package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class TropicalAir extends Air {
    private double co2Level;

    public TropicalAir(String type, String name, double mass, double humidity, double temperature, double oxygenLevel,
                       double co2Level) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;

        super.setAirQuality((oxygenLevel * 2) + (humidity * 0.5) - (co2Level * 0.01));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(82);

        super.setToxicityAQ(Entity.roundScore(Entity.normalizeScore(super.computeToxicity())));
    }

    @Override
    public void storm(double stormValue) {
        super.setAirQuality(super.getAirQuality() + stormValue * 0.3);
    }

    @Override
    public String getSpecificPropertyName() {
        return "co2Level";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(Entity.roundScore(Entity.normalizeScore(co2Level)));
    }
}
