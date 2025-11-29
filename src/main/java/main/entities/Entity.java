package main.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Implements the basic entity.
 */
@Getter
@Setter
public abstract class Entity {
    private String type;
    private String name;
    private double mass;
    private int scanTimestamp;

    public static final int MAX_VALUE_INT = 100;
    public static final double MAX_VALUE_DOUBLE = 100.0;

    public Entity(final String type, final String name, final double mass) {
        this.type = type;
        this.name = name;
        this.mass = mass;
        this.scanTimestamp = Integer.MAX_VALUE;
    }

    /**
     * Normalizes the score using the given formula.
     * @param score the score to be normalized
     * @return the normalized score
     */
    public static double normalizeScore(final double score) {
        return Math.max(0, Math.min(MAX_VALUE_INT, score));
    }

    /**
     * Rounds the score using the given formula.
     * @param score the score to be rounded
     * @return the rounded score
     */
    public static double roundScore(final double score) {
        return Math.round(score * MAX_VALUE_DOUBLE) / MAX_VALUE_DOUBLE;
    }

    /**
     * Interprets the score to either poor, moderate or good.
     * @param score the score to be interpreted
     * @return poor/moderate/good
     */
    public static String interpretQuality(final double score) {
        final int poorThreshold = 40;
        final int moderateThershold = 70;

        if (score < poorThreshold) {
            return "poor";
        }
        if (score < moderateThershold) {
            return "moderate";
        }
        return "good";
    }
}
