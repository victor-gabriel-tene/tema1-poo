package main.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Implements the Animal entity.
 */
@Getter
@Setter
public abstract class Animal extends Entity {
    private String state;
    private double attackProbability;
    private double organicMatterToAdd = 0.0;
    private boolean moved = false;

    public Animal(final String type, final String name, final double mass) {
        super(type, name, mass);
        this.state = "hungry";
    }

    /**
     * Computes the attack probability of an animal.
     * @param probability the probability of each animal type
     * @return the attack probability
     */
    public static double computeAttackProbability(final int probability) {
        final double attackProbabilityDivider = 10.0;
        return (MAX_VALUE_INT - probability) / attackProbabilityDivider;
    }

    /**
     * Checks whether the animal is carnivore or parasite.
     * @return true if the animal is carnivore or parasite, false otherwise
     */
    public boolean isCarnivoreOrParasite() {
        return super.getType().equals("Carnivores") || super.getType().equals("Parasites");
    }

    /**
     * Implements the Animal -> Soil interaction.
     * @param soil the soil that interacts with the animal
     */
    public void interactWith(final Soil soil) {
        double score = soil.getOrganicMatter() + organicMatterToAdd;
        this.organicMatterToAdd = 0.0;

        if (state.equals("well-fed")) {
            soil.setOrganicMatter(Entity.roundScore(score));
        }
    }
}
