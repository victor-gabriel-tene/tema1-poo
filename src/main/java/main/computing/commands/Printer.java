package main.computing.commands;

import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Entity;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Implements all commands used for printing information.
 */
public final class Printer {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    public Printer(final Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    /**
     * Prints the data about each entity (air, soil, water, plant, animal) from cell (x, y).
     * @param timestamp the timestamp of the current command
     * @param x the x-coordinate of the cell
     * @param y the y-coordinate of the cell
     */
    public void printEnvConditions(final int timestamp, final int x, final int y) {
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

    /**
     * Prints the number of entities, the air quality and the soil quality of each cell of the map.
     * @param timestamp the timestamp of the current command
     */
    public void printMap(final int timestamp) {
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

    /**
     * Prints the TerraBot's remaining battery capacity.
     * @param timestamp the timestamp of the current command
     */
    public void getEnergyStatus(final int timestamp) {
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

    /**
     * Prints the TerraBot's database where the learned facts are stored.
     * @param timestamp the timestamp of the current command
     * @param inventory the TerraBot's inventory storing all the entities that were scanned so far
     * @param knowledgeBase the TerraBot's database storing all the facts that were learned so far
     */
    public void printKnowledgeBase(final int timestamp, final ArrayList<Entity> inventory,
                                   final HashMap<String, ArrayList<String>> knowledgeBase) {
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
