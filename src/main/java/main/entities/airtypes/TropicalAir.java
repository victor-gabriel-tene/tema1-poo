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

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(82);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        double score = (super.getOxygenLevel() * 2) + (super.getHumidity() * 0.5) - (co2Level * 0.01);
        return Entity.roundScore(Entity.normalizeScore(score));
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
