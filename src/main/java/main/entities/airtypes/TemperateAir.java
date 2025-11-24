package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class TemperateAir extends Air {
    private double pollenLevel;

    public TemperateAir(String type, String name, double mass, double humidity, double temperature, double oxygenLevel,
                        double pollenLevel) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.pollenLevel = pollenLevel;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(84);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        double score = (super.getOxygenLevel() * 2) + (super.getHumidity() * 0.7) - (pollenLevel * 0.1);
        return Entity.roundScore(Entity.normalizeScore(score));
    }

    @Override
    public String getSpecificPropertyName() {
        return "pollenLevel";
    }

    @Override
    public String getSpecificPropertyValue() {
        return String.valueOf(pollenLevel);
    }
}
