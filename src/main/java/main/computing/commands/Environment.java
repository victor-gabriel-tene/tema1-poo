package main.computing.commands;

import main.computing.map.Cell;
import main.entities.Entity;
import main.entities.Air;
import main.entities.Soil;
import main.entities.Water;
import main.entities.Plant;
import main.entities.Animal;

import static main.computing.commands.Simulation.isInsideMap;

/**
 * Implements the methods that compute the interactions between entities every timestamp
 */
public final class Environment {
    private final Simulation simulation;
    private final Cell[][] map;

    public static final double ORGANIC_MATTER1 = 0.5;
    public static final double ORGANIC_MATTER2 = 0.8;

    public Environment(final Simulation simulation) {
        this.simulation = simulation;
        this.map = simulation.getMap();
    }

    /**
     * Processes the Air -> Animal interaction on the given cell
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the current interaction
     */
    private void airInteration(final int x, final int y, final int timestamp) {
        Air air = map[x][y].getAir();
        Animal animal = map[x][y].getAnimal();

        if (animal != null && timestamp > animal.getScanTimestamp()) {
            air.interactWith(animal);
        }
    }

    /**
     * Processes the Soil -> Plant interaction on the given cell
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the current interaction
     */
    private void soilInteraction(final int x, final int y, final int timestamp) {
        Soil soil = map[x][y].getSoil();
        Plant plant = map[x][y].getPlant();

        if (plant != null && timestamp > plant.getScanTimestamp()) {
            soil.interactWith(plant);
            if (plant.isDead()) {
                map[x][y].setPlant(null);
            }
        }
    }

    /**
     * Processes the Water -> Air, Water -> Soil and Water -> Plant interactions on the given cell
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the current interaction
     */
    private void waterInteration(final int x, final int y, final int timestamp) {
        Water water = map[x][y].getWater();
        Air air = map[x][y].getAir();
        Soil soil = map[x][y].getSoil();
        Plant plant = map[x][y].getPlant();

        if (water != null && timestamp > water.getScanTimestamp()
                && timestamp % 2 == water.getScanTimestamp() % 2
        ) {
            water.interactWith(air);
            if (!air.isStorm()) {
                air.setAirQuality(air.computeAirQuality());
                air.setToxicityAQ(air.computeToxicity());
            }

            water.interactWith(soil);
            soil.setSoilQuality(soil.computeSoilQuality());
            soil.setBlockProbability(soil.computeBlockProbability());
        }

        if (water != null
                && plant != null
                && timestamp > water.getScanTimestamp()
                && timestamp > plant.getScanTimestamp()
        ) {
            water.interactWith(plant);
            if (plant.isDead()) {
                map[x][y].setPlant(null);
            }
        }
    }

    /**
     * Processes the Plant -> Air interaction on the given cell
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the current interaction
     */
    private void plantInteraction(final int x, final int y, final int timestamp) {
        Plant plant = map[x][y].getPlant();
        Air air = map[x][y].getAir();

        if (plant != null && timestamp > plant.getScanTimestamp()) {
            plant.interactWith(air);
            if (!air.isStorm()) {
                air.setAirQuality(air.computeAirQuality());
                air.setToxicityAQ(air.computeToxicity());
            }
        }
    }

    /**
     * Processes the Animal -> Soil, animal feeding and moving interactions on the given cell
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the current interaction
     */
    private void animalInteraction(final int x, final int y, final int timestamp) {
        Animal animal = map[x][y].getAnimal();
        if (animal != null && timestamp > animal.getScanTimestamp()) {
            Soil soil = map[x][y].getSoil();
            animal.interactWith(soil);

            feedAnimal(x, y, timestamp);

            /*
                it's time for the animal to move to a new cell if it hasn't already moved
                during the current timestamp
            */
            if (timestamp % 2 == animal.getScanTimestamp() % 2 && !animal.isMoved()) {
                moveAnimal(x, y, timestamp);
            }
        }
    }

    /**
     * Finds the appropriate adjacent cell (using the given algorithm) and moves the animal on the
     * new cell, while also eating either an Animal or a Plant/Water there
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the interaction
     */
    private void moveAnimal(final int x, final int y, final int timestamp) {
        // the direction arrays are used to provide the adjacent cells
        final int directionCount = 4;
        final int[] directionX = {0, 1, 0, -1};
        final int[] directionY = {1, 0, -1, 0};

        final int territoryX = simulation.getTerritoryX();
        final int territoryY = simulation.getTerritoryY();

        Animal animal = map[x][y].getAnimal();
        boolean found = false;
        int finalNewX = 0;
        int finalNewY = 0;
        double waterQuality = 0.0;

        // the case where there are both the plant and the water on an adjacent cell
        for (int direction = 0; direction < directionCount; direction++) {
            int newX = x + directionX[direction];
            int newY = y + directionY[direction];

            if (isInsideMap(newX, newY, territoryX,  territoryY)) {
                Water water = map[newX][newY].getWater();
                Plant plant = map[newX][newY].getPlant();
                boolean hasWater = water != null && timestamp > water.getScanTimestamp();
                boolean hasPlant = plant != null && timestamp > plant.getScanTimestamp();

                if (hasWater && hasPlant && water.getWaterQuality() > waterQuality) {
                    /*
                        the case when the animal is not Carnivore/Parasite and cannot move to a
                        adjacent cell that contains an animal
                    */
                    if (!animal.isCarnivoreOrParasite() && map[newX][newY].getAnimal() != null) {
                        continue;
                    }

                    finalNewX = newX;
                    finalNewY = newY;
                    waterQuality = water.getWaterQuality();
                    found = true;
                }
            }
        }

        // the case where there is only a plant on an adjacent cell
        if (!found) {
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX,  territoryY)) {
                    Plant plant = map[newX][newY].getPlant();
                    boolean hasPlant = plant != null && timestamp > plant.getScanTimestamp();

                    if (hasPlant) {
                        /*
                            the case when the animal is not Carnivore/Parasite and cannot move to a
                            adjacent cell that contains an animal
                        */
                        if (!animal.isCarnivoreOrParasite()
                                && map[newX][newY].getAnimal() != null
                        ) {
                            continue;
                        }

                        finalNewX = newX;
                        finalNewY = newY;
                        found = true;
                        break;
                    }
                }
            }
        }

        // the case where there is only water on an adjacent cell
        if (!found) {
            waterQuality = 0.0;
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX, territoryY)) {
                    Water water = map[newX][newY].getWater();
                    boolean hasWater = water != null && timestamp > water.getScanTimestamp();

                    if (hasWater && water.getWaterQuality() > waterQuality) {
                        /*
                            the case when the animal is not Carnivore/Parasite and cannot move to a
                            adjacent cell that contains an animal
                        */
                        if (!animal.isCarnivoreOrParasite()
                                && map[newX][newY].getAnimal() != null
                        ) {
                            continue;
                        }

                        finalNewX = newX;
                        finalNewY = newY;
                        waterQuality = water.getWaterQuality();
                        found = true;
                    }
                }
            }
        }

        // the case where there is neither a plant nor water on an adjacent cell
        if (!found) {
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX, territoryY)) {
                    /*
                        the case when the animal is not Carnivore/Parasite and cannot move to a
                        adjacent cell that contains an animal
                    */
                    if (!animal.isCarnivoreOrParasite() && map[newX][newY].getAnimal() != null) {
                        continue;
                    }

                    finalNewX = newX;
                    finalNewY = newY;
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            return;
        }

        // moves the animal on the new cell
        Animal prey = map[finalNewX][finalNewY].getAnimal();
        animal.setMoved(true);
        map[finalNewX][finalNewY].setAnimal(animal);
        map[x][y].setAnimal(null);

        // eats either an Animal or the Plant/Water from the new cell
        if (animal.isCarnivoreOrParasite() && prey != null) {
            double newMass = animal.getMass() + prey.getMass();
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(ORGANIC_MATTER1);
            animal.setState("well-fed");
        } else {
            feedAnimal(finalNewX, finalNewY, timestamp);
        }
    }

    /**
     * Feeds the animal with the Plant and/or the Water entity from the current cell
     * (based on the given algorithm)
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the interaction
     */
    private void feedAnimal(final int x, final int y, final int timestamp) {
        Animal animal = map[x][y].getAnimal();
        Water water = map[x][y].getWater();
        Plant plant = map[x][y].getPlant();

        boolean waterExists = water != null && timestamp > water.getScanTimestamp();
        boolean plantExists = plant != null && timestamp > plant.getScanTimestamp();

        if (waterExists && plantExists) {
            final double intakeRate = 0.08;
            double plantMass = plant.getMass();
            double waterToDrink = Math.min(animal.getMass() * intakeRate, water.getMass());

            map[x][y].setPlant(null);

            water.setMass(water.getMass() - waterToDrink);
            if (water.getMass() == 0) {
                map[x][y].setWater(null);
            }

            double newMass = animal.getMass() + plantMass + waterToDrink;
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(ORGANIC_MATTER2);
            animal.setState("well-fed");
        } else if (plantExists) {
            double plantMass = plant.getMass();
            map[x][y].setPlant(null);

            double newMass = animal.getMass() + plantMass;
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(ORGANIC_MATTER1);
            animal.setState("well-fed");
        } else if (waterExists) {
            final double intakeRate = 0.08;
            double waterToDrink = Math.min(animal.getMass() * intakeRate, water.getMass());

            water.setMass(water.getMass() - waterToDrink);
            if (water.getMass() == 0) {
                map[x][y].setWater(null);
            }

            double newMass = animal.getMass() + waterToDrink;
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(ORGANIC_MATTER1);
            animal.setState("well-fed");
        } else {
            animal.setState("hungry");
        }
    }

    /**
     * Resets the moved state of the animal (whether an animal has moved at the current timestamp).
     * Used after completing all the interactions of the current timestamp.
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param timestamp the timestamp of the interaction
     */
    private void resetAnimal(final int x, final int y, final int timestamp) {
        Animal animal = map[x][y].getAnimal();
        if (animal != null && timestamp > animal.getScanTimestamp()) {
            animal.setMoved(false);
        }
    }

    /**
     * Computes all interactions on the entire map between the given timestamps.
     * @param lastTimestamp the last timestamp when an interaction has occured
     * @param currentTimestamp the current timestamp until interactions need to be computed
     */
    public void computeInteractions(final int lastTimestamp, final int currentTimestamp) {
        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();

        for (int timestamp = lastTimestamp + 1; timestamp <= currentTimestamp; timestamp++) {
            for (int x = 0; x < territoryX; x++) {
                for (int y = 0; y < territoryY; y++) {
                    airInteration(x, y, timestamp);
                    soilInteraction(x, y, timestamp);
                    waterInteration(x, y, timestamp);
                    plantInteraction(x, y, timestamp);
                    animalInteraction(x, y, timestamp);
                }
            }

            for (int x = 0; x < territoryX; x++) {
                for (int y = 0; y < territoryY; y++) {
                    resetAnimal(x, y, timestamp);
                }
            }
        }
    }
}
