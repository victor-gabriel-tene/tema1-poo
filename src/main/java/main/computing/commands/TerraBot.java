package main.computing.commands;

import fileio.CommandInput;
import lombok.Getter;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Air;
import main.entities.Animal;
import main.entities.Plant;
import main.entities.Soil;

@Getter
public class TerraBot {
    private static final int[] directionX = { 0, 1, 0, -1 };
    private static final int[] directionY = { 1, 0, -1, 0 };

    private final Simulation simulation;
    private final OutputHandler outputHandler;

    private int x = 0;
    private int y = 0;

    public TerraBot(Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    private static boolean isInsideMap(int x, int y, int size1, int size2) {
        return x >= 0 && y >= 0 && x < size1 && y < size2;
    }

    public void moveRobot(int timestamp) {
        if (!simulation.hasStarted()) {
            outputHandler.simulationOutput("moveRobot",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("moveRobot",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        int battery = simulation.getEnergyPoints();

        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        int bestScore = Integer.MAX_VALUE;
        int bestX = 0, bestY = 0;

        for (int direction = 0; direction < directionX.length; direction++) {
            int newX = x + directionX[direction];
            int newY = y + directionY[direction];

            if (isInsideMap(newX, newY, territoryX, territoryY)) {
                Cell cell = map[newX][newY];

                int count = 0;
                double sum = 0.0;

                Soil soil = cell.getSoil();
                if (soil != null) {
                    sum += soil.getBlockProbability();
                    count++;
                }

                Air air = cell.getAir();
                if (air != null) {
                    sum += air.getToxicityAQ();
                    count++;
                }

                Animal animal = cell.getAnimal();
                if (animal != null) {
                    sum += animal.getAttackProbability();
                    count++;
                }

                Plant plant = cell.getPlant();
                if (plant != null) {
                    sum += plant.getBlockProbability();
                    count++;
                }

                double mean = Math.abs(sum / count);
                int score = (int) Math.round(mean);

                if (battery - score >= 0 && score < bestScore) {
                    bestScore = score;
                    bestX = newX;
                    bestY = newY;
                }
            }
        }

        if (bestScore == Integer.MAX_VALUE) {
            outputHandler.simulationOutput("moveRobot",
                    "ERROR: Not enough battery left. Cannot perform action",
                    timestamp);
            return;
        }

        simulation.setEnergyPoints(battery - bestScore);
        this.x = bestX;
        this.y = bestY;

        String output = String.format("The robot has successfully moved to position (%d, %d).", this.x, this.y);
        outputHandler.simulationOutput("moveRobot", output, timestamp);
    }

    public void rechargeBattery(int timestamp, CommandInput commandInput) {
        if (!simulation.hasStarted()) {
            outputHandler.simulationOutput("rechargeBattery",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("rechargeBattery",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        int timeToCharge = commandInput.getTimeToCharge();
        int battery = simulation.getEnergyPoints();
        simulation.setEnergyPoints(battery + timeToCharge);
        simulation.setChargingTimestamp(timestamp + timeToCharge);

        outputHandler.simulationOutput("rechargeBattery",
                "Robot battery is charging.",
                timestamp);
    }
}
