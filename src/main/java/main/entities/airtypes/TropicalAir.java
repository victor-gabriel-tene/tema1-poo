package main.entities.airtypes;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Entity;

@Getter
@Setter
public class TropicalAir extends Air {
    private double co2Level;
    final int maxScore = 82;

    public TropicalAir(String name, double mass, int x, int y, double humidity, double temperature, double oxygenLevel,
                       double co2Level) {
        super(name, mass, x, y, humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;

        super.setAirQuality((oxygenLevel * 2) + (humidity * 0.5) - (co2Level * 0.01));
        super.setAirQuality(Entity.roundScore(Entity.normalizeScore(super.getAirQuality())));

        super.setMaxScore(82);
    }

    @Override
    public void storm(double stormValue) {
        super.setAirQuality(super.getAirQuality() + stormValue * 0.3);
    }
}
