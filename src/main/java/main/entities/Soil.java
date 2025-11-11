package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Soil extends Entity {
    private double nitrogen;
    private double waterRetention;
    private double soilpH;
    private double organicMatter;
    private double soilQuality;
    private double blockProbability;

    public Soil(String name, double mass, int x, int y, double nitrogen, double waterRetention, double soilpH,
                double organicMatter) {
        super(name, mass, x, y);
        this.nitrogen = nitrogen;
        this.waterRetention = waterRetention;
        this.soilpH = soilpH;
        this.organicMatter = organicMatter;
    }

    private double normalizeScore() {
        return Math.max(0, Math.min(100, soilQuality));
    }

    private double roundScore(double score) {
        return Math.round(score * 100.0) / 100.0;
    }

    public String interpretSoilQuality() {
        final double score = roundScore(this.normalizeScore());
        if (score < 40) {
            return "Poor";
        }
        if (score < 70) {
            return "Moderate";
        }
        return "Good";
    }
}
