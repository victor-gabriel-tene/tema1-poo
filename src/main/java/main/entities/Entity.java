package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Entity {
    private String name;
    private double mass;
    private int x;
    private int y;

    public Entity(String name, double mass, int x, int y) {
        this.name = name;
        this.mass = mass;
        this.x = x;
        this.y = y;
    }

    public static double normalizeScore(double score) {
        return Math.max(0, Math.min(100, score));
    }

    public static double roundScore(double score) {
        return Math.round(score * 100.0) / 100.0;
    }

    public static String interpretQuality(double score) {
        if (score < 40) {
            return "Poor";
        }
        if (score < 70) {
            return "Moderate";
        }
        return "Good";
    }
}
