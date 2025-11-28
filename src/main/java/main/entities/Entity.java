package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Entity {
    private String type;
    private String name;
    private double mass;
    private int scanTimestamp;

    public Entity(String type, String name, double mass) {
        this.type = type;
        this.name = name;
        this.mass = mass;
        this.scanTimestamp = Integer.MAX_VALUE;
    }

    public static double  normalizeScore(double score) {
        return Math.max(0, Math.min(100, score));
    }

    public static double roundScore(double score) {
        return Math.round(score * 100.0) / 100.0;
    }

    public static String interpretQuality(double score) {
        if (score < 40) {
            return "poor";
        }
        if (score < 70) {
            return "moderate";
        }
        return "good";
    }
}
