package main.computing.commands;

import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.*;

import java.util.ArrayList;
import java.util.HashMap;

public class Debug {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    public Debug(Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    public void printEnvConditions(int timestamp, int x, int y) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("printEnvConditions",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("printEnvConditions",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        Cell[][] map = simulation.getMap();
        outputHandler.printEnvConditionsOutput(timestamp, map[x][y]);
    }

    public void printMap(int timestamp) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("printMap",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("printMap",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        int[][] entityCount = new int[territoryX][territoryY];
        for (int x = 0; x < territoryX; x++) {
            for (int y = 0; y < territoryY; y++) {
                int hasWater = (map[x][y].getWater() != null ? 1 : 0);
                int hasAnimal = (map[x][y].getAnimal() != null ? 1 : 0);
                int hasPlant =  (map[x][y].getPlant() != null ? 1 : 0);
                entityCount[x][y] = hasWater + hasAnimal + hasPlant;
            }
        }

        double[][] airQuality = new double[territoryX][territoryY];
        for (int x = 0; x < territoryX; x++) {
            for (int y = 0; y < territoryY; y++) {
                airQuality[x][y] = map[x][y].getAir().getAirQuality();
            }
        }

        double[][] soilQuality = new double[territoryX][territoryY];
        for (int x = 0; x < territoryX; x++) {
            for (int y = 0; y < territoryY; y++) {
                soilQuality[x][y] = map[x][y].getSoil().getSoilQuality();
            }
        }

        outputHandler.printMapOutput(timestamp, entityCount, airQuality, soilQuality);
    }

    public void getEnergyStatus(int timestamp) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("getEnergyStatus",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("getEnergyStatus",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        int energyPoints = simulation.getEnergyPoints();
        String output = String.format("TerraBot has %d energy points left.", energyPoints);
        outputHandler.simulationOutput("getEnergyStatus", output, timestamp);
    }

    public void printKnowledgeBase(int timestamp, ArrayList<Entity> inventory,
                                   HashMap<String, ArrayList<String>> knowledgeBase) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("learnFact",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("learnFact",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        outputHandler.knowledgeBaseOutput(timestamp, inventory, knowledgeBase);
    }
}
