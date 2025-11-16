package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Animal extends Entity {
    private String state;
    private double attackProbability;

    public Animal(String type, String name, double mass) {
        super(type, name, mass);
        this.state = "hungry";
    }

    public static double computeAttackProbability(int probability) {
        return (100 - probability) / 10.0;
    }
}
