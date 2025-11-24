package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

import static java.lang.Math.abs;

@Getter
@Setter
public class PolarAir extends Air {
    private double iceCrystalConcentration;

    public PolarAir(String type, String name, double mass, double humidity, double temperature,
                    double oxygenLevel, double iceCrystalConcentration) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.iceCrystalConcentration = iceCrystalConcentration;

        super.setAirQuality(this.computeAirQuality());
        super.setMaxScore(142);
        super.setToxicityAQ(super.computeToxicity());
    }

    @Override
    public double computeAirQuality() {
        double score = (super.getOxygenLevel() * 2) +
                (100 - abs(super.getTemperature())) -
                (iceCrystalConcentration * 0.05);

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
