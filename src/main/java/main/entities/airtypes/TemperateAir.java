package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class TemperateAir extends Air {
    private double pollenLevel;

    public TemperateAir(String name, double mass, double humidity, double temperature, double oxygenLevel,
                        double pollenLevel) {
        super(name, mass, humidity, temperature, oxygenLevel);
        this.pollenLevel = pollenLevel;

        super.setAirQuality((oxygenLevel * 2) + (humidity * 0.7) - (pollenLevel * 0.1));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(84);
    }

    @Override
    public void storm(double stormValue) {
        super.setAirQuality(super.getAirQuality());
    }

    @Override
    public String getSpecificProperty() {
        return String.valueOf(pollenLevel);
    }
}
