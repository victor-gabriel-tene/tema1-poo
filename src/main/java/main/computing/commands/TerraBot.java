package main.computing.commands;

import fileio.CommandInput;
import lombok.Getter;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.*;

import java.util.ArrayList;
import java.util.HashMap;

@Getter
public class TerraBot {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    private int x = 0;
    private int y = 0;

    private final ArrayList<Entity> inventory;
    private final HashMap<String, ArrayList<String>> facts;

    public TerraBot(Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
        this.inventory = new ArrayList<>();
        this.facts = new HashMap<>();
    }

    private static boolean isInsideMap(int x, int y, int size1, int size2) {
        return x >= 0 && y >= 0 && x < size1 && y < size2;
    }

    public void moveRobot(int timestamp) {
        if (!simulation.isStarted()) {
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

        final int directionCount = 4;
        final int[] directionX = { 0, 1, 0, -1 };
        final int[] directionY = { 1, 0, -1, 0 };

        int battery = simulation.getEnergyPoints();

        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        int bestScore = Integer.MAX_VALUE;
        int bestX = 0, bestY = 0;

        for (int direction = 0; direction < directionCount; direction++) {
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
        if (!simulation.isStarted()) {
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

    public void scanObject(int timestamp, CommandInput commandInput) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("scanObject",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("scanObject",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        final int scanCost = 7;
        int battery = simulation.getEnergyPoints();
        if (battery - scanCost < 0) {
            outputHandler.simulationOutput("scanObject",
                    "ERROR: Not enough battery left. Cannot perform action",
                    timestamp);
            return;
        }

        String color = commandInput.getColor();
        String smell = commandInput.getSmell();
        String sound = commandInput.getSound();
        Cell[][] map = simulation.getMap();

        if (color.equals("none") && smell.equals("none") && sound.equals("none")) {
            Water water = map[x][y].getWater();

            if (water == null) {
                outputHandler.simulationOutput("scanObject",
                        "ERROR: Object not found. Cannot perform action",
                        timestamp);
                return;
            }

            simulation.setEnergyPoints(battery - scanCost);
            water.setScanTimestamp(timestamp);
            inventory.add(water);

            outputHandler.simulationOutput("scanObject",
                    "The scanned object is water.",
                    timestamp);
        } else if (!color.equals("none") && !smell.equals("none") && sound.equals("none")) {
            Plant plant = map[x][y].getPlant();

            if (plant == null) {
                outputHandler.simulationOutput("scanObject",
                        "ERROR: Object not found. Cannot perform action",
                        timestamp);
                return;
            }

            simulation.setEnergyPoints(battery - scanCost);
            plant.setScanTimestamp(timestamp);
            inventory.add(plant);

            outputHandler.simulationOutput("scanObject",
                    "The scanned object is a plant.",
                    timestamp);
        } else if (!color.equals("none") && !smell.equals("none") && !sound.equals("none")) {
            Animal animal = map[x][y].getAnimal();

            if (animal == null) {
                outputHandler.simulationOutput("scanObject",
                        "ERROR: Object not found. Cannot perform action",
                        timestamp);
                return;
            }

            simulation.setEnergyPoints(battery - scanCost);
            animal.setScanTimestamp(timestamp);
            inventory.add(animal);

            outputHandler.simulationOutput("scanObject",
                    "The scanned object is an animal.",
                    timestamp);
        }
    }

    public void learnFact(int timestamp, CommandInput commandInput) {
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

        String subject = commandInput.getSubject();
        String components = commandInput.getComponents();
        boolean found = false;

        final int learnFactCost = 2;
        int battery = simulation.getEnergyPoints();
        if (battery - learnFactCost < 0) {
            outputHandler.simulationOutput("learnFact",
                    "ERROR: Not enough battery left. Cannot perform action",
                    timestamp);
            return;
        }

        for (Entity item : inventory) {
            if (item.getName().equals(components)) {
                ArrayList<String> itemFacts = facts.get(item.getName());
                if (itemFacts == null) {
                    itemFacts = new ArrayList<>();
                }
                itemFacts.add(subject);
                facts.put(components, itemFacts);

                simulation.setEnergyPoints(battery - learnFactCost);
                found = true;
                break;
            }
        }

        if (!found) {
            outputHandler.simulationOutput("learnFact",
                    "ERROR: Subject not yet saved. Cannot perform action",
                    timestamp);
            return;
        }
        outputHandler.simulationOutput("learnFact",
                "The fact has been successfully saved in the database.",
                timestamp);
    }
}
