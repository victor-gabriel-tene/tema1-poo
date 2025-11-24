package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Animal extends Entity {
    private String state;
    private double attackProbability;
    private double organicMatterToAdd = 0.0;

    public Animal(String type, String name, double mass) {
        super(type, name, mass);
        this.state = "hungry";
    }

    public static double computeAttackProbability(int probability) {
        return (100 - probability) / 10.0;
    }

    public boolean isCarnivoreOrParasite() {
        return state.equals("Carnivores") || state.equals("Parasites");
    }

    public void interactWith(Soil soil) {
        double score = soil.getOrganicMatter() + organicMatterToAdd;
        this.organicMatterToAdd = 0.0;

        if (state.equals("well-fed")) {
            soil.setOrganicMatter(Entity.roundScore(Entity.normalizeScore(score)));
        }
    }
}
