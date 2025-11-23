package main.computing.commands;

import lombok.Getter;
import lombok.Setter;
import main.computing.io.InputHandler;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.*;

@Getter
@Setter
public class Simulation {
    private int simulationId = 0;
    private boolean started = false;

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    private Cell[][] map;
    private int territoryX;
    private int territoryY;
    private int energyPoints;
    private int chargingTimestamp;

    public Simulation(InputHandler inputHandler, OutputHandler outputHandler) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    public void startSimulation(int timestamp) {
        if (started) {
            outputHandler.simulationOutput("startSimulation",
                    "ERROR: Simulation already started. Cannot perform action",
                    timestamp);
            return;
        }

        territoryX = inputHandler.loadTerritoryX(simulationId);
        territoryY = inputHandler.loadTerritoryY(simulationId);
        energyPoints = inputHandler.loadEnergyPoints(simulationId);
        map = inputHandler.loadMap(territoryX, territoryY, simulationId);
        started = true;
        chargingTimestamp = 0;
        simulationId++;

        outputHandler.simulationOutput("startSimulation",
                "Simulation has started.",
                timestamp);
    }

    public void endSimulation(int timestamp) {
        if (!started) {
            outputHandler.simulationOutput("endSimulation",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }

        territoryX = 0;
        territoryY = 0;
        energyPoints = 0;
        map = null;
        started = false;
        chargingTimestamp = 0;

        outputHandler.simulationOutput("endSimulation",
                "Simulation has ended.",
                timestamp);
    }

    public void computeInteractions(int lastTimestamp, int currentTimestamp) {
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
