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
    private boolean storm;

    public Air(String type, String name, double mass, double humidity, double temperature, double oxygenLevel) {
        super(type, name, mass);

        this.humidity = humidity;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
    }

    public abstract double computeAirQuality();
    public abstract String getSpecificPropertyName();
    public abstract String getSpecificPropertyValue();

    public double computeToxicity() {
        double score = 100 * (1 - this.airQuality / this.maxScore);
        return Entity.roundScore(Entity.normalizeScore(score));
    }
    public boolean isToxic() {
        return toxicityAQ > (0.8 * maxScore);
    }

    public void interactWith(Animal animal) {
        if (animal == null) {
            return;
        }

        if (this.isToxic()) {
            animal.setState("sick");
        }
    }
}
