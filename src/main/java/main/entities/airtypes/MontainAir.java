package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class MontainAir extends Air {
    private double altitude;

    public MontainAir(String type, String name, double mass, double humidity, double temperature, double oxygenLevel,
                      double altitude) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.altitude = altitude;

        double oxygenFactor = oxygenLevel - (altitude / 1000 * 0.5);
        super.setAirQuality((oxygenFactor * 2) + (humidity * 0.6));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(78);

        super.setToxicityAQ(Entity.roundScore(Entity.normalizeScore(super.computeToxicity())));
    }

    @Override
    public void storm(double stormValue) {
        super.setAirQuality(super.getAirQuality() - stormValue * 0.1);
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
