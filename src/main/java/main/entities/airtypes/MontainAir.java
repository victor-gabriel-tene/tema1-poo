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

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(78);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        double oxygenFactor = super.getOxygenLevel() - (altitude / 1000 * 0.5);
        double score = (oxygenFactor * 2) + (super.getHumidity() * 0.6);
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
