package main.computing.commands;

import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.*;

public class Debug {
    private Simulation simulation;
    private OutputHandler outputHandler;

    public Debug(Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    public void printEnvConditions(int timestamp, int x, int y) {
        if (!simulation.hasStarted()) {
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
        if (!simulation.hasStarted()) {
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

        Cell[][] map = simulation.getMap();

        int[][] entityCount = new int[map.length][map[0].length];
        for (int x = 0; x < map.length; x++) {
            for (int y = 0; y < map[x].length; y++) {
                int hasWater = (map[x][y].getWater() != null ? 1 : 0);
                int hasAnimal = (map[x][y].getAnimal() != null ? 1 : 0);
                int hasPlant =  (map[x][y].getPlant() != null ? 1 : 0);
                entityCount[x][y] = hasWater + hasAnimal + hasPlant;
            }
        }

        double[][] airQuality = new double[map.length][map[0].length];
        for (int x = 0; x < map.length; x++) {
            for (int y = 0; y < map[x].length; y++) {
                airQuality[x][y] = map[x][y].getAir().getAirQuality();
            }
        }

        double[][] soilQuality = new double[map.length][map[0].length];
        for (int x = 0; x < map.length; x++) {
            for (int y = 0; y < map[x].length; y++) {
                soilQuality[x][y] = map[x][y].getSoil().getSoilQuality();
            }
        }

        outputHandler.printMapOutput(timestamp, entityCount, airQuality, soilQuality);
    }

    public void getEnergyStatus(int timestamp) {
        if (!simulation.hasStarted()) {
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
}
