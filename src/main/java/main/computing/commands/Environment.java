package main.computing.commands;

import main.computing.map.Cell;
import main.entities.*;

public class Environment {
    private final Simulation simulation;
    Cell[][] map;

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
            air.setAirQuality(air.computeAirQuality());
            air.setToxicityAQ(air.computeToxicity());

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
            air.setAirQuality(air.computeAirQuality());
            air.setToxicityAQ(air.computeToxicity());
        }
    }

    private void animalInteraction(int x, int y, int timestamp) {

    }

    public void computeInteractions(int lastTimestamp, int currentTimestamp) {
        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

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
        }
    }
}
