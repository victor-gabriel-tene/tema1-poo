package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Air extends Entity {
    private double humidity;
    private double temperature;
    private double oxygenLevel;
    private double airQuality;
    private double toxicityAQ;
    private double maxScore;

    public Air(String type, String name, double mass, double humidity, double temperature, double oxygenLevel) {
        super(type, name, mass);

        this.humidity = humidity;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
    }

    public double computeToxicity() {
        return 100 * (1 - this.airQuality / this.maxScore);
    }

    public boolean isToxic() {
        return toxicityAQ > (0.8 * maxScore);
    }

    public abstract void storm(double stormValue);

    public abstract String getSpecificPropertyName();
    public abstract String getSpecificPropertyValue();
}
