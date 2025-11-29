package main.computing.commands;

import main.computing.map.Cell;
import main.entities.*;

public class Environment {
    private final Simulation simulation;
    private final Cell[][] map;

    public Environment(Simulation simulation) {
        this.simulation = simulation;
        this.map = simulation.getMap();
    }

    private void airInteration(int x, int y, int timestamp) {
        Air air = map[x][y].getAir();
        Animal animal = map[x][y].getAnimal();

        if (animal != null && timestamp > animal.getScanTimestamp()) {
            air.interactWith(animal);
        }
    }

    private void soilInteraction(int x, int y, int timestamp) {
        Soil soil = map[x][y].getSoil();
        Plant plant = map[x][y].getPlant();

        if (plant != null && timestamp > plant.getScanTimestamp()) {
            soil.interactWith(plant);
            if (plant.isDead()) {
                map[x][y].setPlant(null);
            }
        }
    }

    private void waterInteration(int x, int y, int timestamp) {
        Water water = map[x][y].getWater();
        Air air = map[x][y].getAir();
        Soil soil = map[x][y].getSoil();
        Plant plant = map[x][y].getPlant();

        if (water != null && timestamp > water.getScanTimestamp() &&
                timestamp % 2 == water.getScanTimestamp() % 2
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

        if (
                water != null &&
                plant != null &&
                timestamp > water.getScanTimestamp() &&
                timestamp > plant.getScanTimestamp()
        ) {
            water.interactWith(plant);
            if (plant.isDead()) {
                map[x][y].setPlant(null);
            }
        }
    }

    private void plantInteraction(int x, int y, int timestamp) {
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

    private void animalInteraction(int x, int y, int timestamp) {
        Animal animal = map[x][y].getAnimal();
        if (animal != null && timestamp > animal.getScanTimestamp()) {
            Soil soil = map[x][y].getSoil();
            animal.interactWith(soil);

            feedAnimal(x, y, timestamp);
            if (timestamp % 2 == animal.getScanTimestamp() % 2 && !animal.isMoved()) {
                moveAnimal(x, y, timestamp);
            }
        }
    }

    private static boolean isInsideMap(int x, int y, int size1, int size2) {
        return x >= 0 && y >= 0 && x < size1 && y < size2;
    }

    private void moveAnimal(int x, int y, int timestamp) {
        final int directionCount = 4;
        final int[] directionX = { 0, 1, 0, -1 };
        final int[] directionY = { 1, 0, -1, 0 };

        final int territoryX = simulation.getTerritoryX();
        final int territoryY = simulation.getTerritoryY();

        Animal animal = map[x][y].getAnimal();
        boolean found = false;
        int finalNewX = 0;
        int finalNewY = 0;
        double waterQuality = 0.0;

        // plant & water
        for (int direction = 0; direction < directionCount; direction++) {
            int newX = x + directionX[direction];
            int newY = y + directionY[direction];

            if (isInsideMap(newX, newY, territoryX,  territoryY)) {
                Water water = map[newX][newY].getWater();
                Plant plant = map[newX][newY].getPlant();
                boolean hasWater = water != null && timestamp > water.getScanTimestamp();
                boolean hasPlant = plant != null && timestamp > plant.getScanTimestamp();

                if (hasWater && hasPlant && water.getWaterQuality() > waterQuality) {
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

        // only plant
        if (!found) {
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX,  territoryY)) {
                    Plant plant = map[newX][newY].getPlant();
                    boolean hasPlant = plant != null && timestamp > plant.getScanTimestamp();

                    if (hasPlant) {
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
        }

        // only water
        if (!found) {
            waterQuality = 0.0;
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX, territoryY)) {
                    Water water = map[newX][newY].getWater();
                    boolean hasWater = water != null && timestamp > water.getScanTimestamp();

                    if (hasWater && water.getWaterQuality() > waterQuality) {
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
        }

        // no plant & no water
        if (!found) {
            for (int direction = 0; direction < directionCount; direction++) {
                int newX = x + directionX[direction];
                int newY = y + directionY[direction];

                if (isInsideMap(newX, newY, territoryX, territoryY)) {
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

        Animal prey = map[finalNewX][finalNewY].getAnimal();
        animal.setMoved(true);
        map[finalNewX][finalNewY].setAnimal(animal);
        map[x][y].setAnimal(null);

        if (animal.isCarnivoreOrParasite() && prey != null) {
            double newMass = animal.getMass() + prey.getMass();
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(0.5);
            animal.setState("well-fed");
        } else {
            feedAnimal(finalNewX, finalNewY, timestamp);
        }
    }

    private void feedAnimal(int x, int y, int timestamp) {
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
            animal.setOrganicMatterToAdd(0.8);
            animal.setState("well-fed");
        } else if (plantExists) {
            double plantMass = plant.getMass();
            map[x][y].setPlant(null);

            double newMass = animal.getMass() + plantMass;
            animal.setMass(Entity.roundScore(newMass));
            animal.setOrganicMatterToAdd(0.5);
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
            animal.setOrganicMatterToAdd(0.5);
            animal.setState("well-fed");
        } else {
            animal.setState("hungry");
        }
    }

    private void resetAnimal(int x, int y, int timestamp) {
        Animal animal = map[x][y].getAnimal();
        if (animal != null && timestamp > animal.getScanTimestamp()) {
            animal.setMoved(false);
        }
    }

    public void computeInteractions(int lastTimestamp, int currentTimestamp) {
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
