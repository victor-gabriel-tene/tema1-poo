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

    public PolarAir(String type, String name, double mass, double humidity, double temperature, double oxygenLevel,
                    double iceCrystalConcentration) {
        super(type, name, mass, humidity, temperature, oxygenLevel);
        this.iceCrystalConcentration = iceCrystalConcentration;

        super.setAirQuality((oxygenLevel * 2) + (100 - abs(temperature)) - (iceCrystalConcentration * 0.05));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(142);

        super.setToxicityAQ(Entity.roundScore(Entity.normalizeScore(super.computeToxicity())));
    }

    @Override
    public void storm(double stormValue) {
        super.setAirQuality(super.getAirQuality() - stormValue * 0.2);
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
