package main.computing.commands;

import main.computing.map.Cell;
import main.entities.*;

public class Environment {
    private Simulation simulation;

    public Environment(Simulation simulation) {
        this.simulation = simulation;
    }

    public void computeInteractions(int lastTimestamp, int currentTimestamp) {
        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        for (int timestamp = lastTimestamp + 1; timestamp <= currentTimestamp; timestamp++) {
            for (int x = 0; x < territoryX; x++) {
                for (int y = 0; y < territoryY; y++) {
                    Air air = map[x][y].getAir();
                    Soil soil = map[x][y].getSoil();
                    Water water = map[x][y].getWater();
                    Plant plant = map[x][y].getPlant();
                    Animal animal = map[x][y].getAnimal();

                    if (animal != null && timestamp > animal.getScanTimestamp()) {
                        air.interactWith(animal);
                    }

                    if (plant != null && timestamp > plant.getScanTimestamp()) {
                        soil.interactWith(plant);
                        if (plant.isDead()) {
                            map[x][y].setPlant(null);
                        }
                    }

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

                    if (plant != null && timestamp > plant.getScanTimestamp()) {
                        plant.interactWith(air);
                        air.setAirQuality(air.computeAirQuality());
                        air.setToxicityAQ(air.computeToxicity());
                    }
                }
            }
        }
    }
}
