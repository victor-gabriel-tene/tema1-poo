package main.computing.commands;

import fileio.CommandInput;
import lombok.Getter;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Entity;
import main.entities.Air;
import main.entities.Soil;
import main.entities.Water;
import main.entities.Plant;
import main.entities.Animal;

import java.util.ArrayList;
import java.util.HashMap;

import static main.computing.commands.Simulation.isInsideMap;

/**
 * Implements the functionality of the TerraBot.
 * Stores the inventory of scanned objects and the database of learned facts.
 */
@Getter
public class TerraBot {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    private int x = 0;
    private int y = 0;

    private final ArrayList<Entity> inventory;
    private final HashMap<String, ArrayList<String>> facts;

    public TerraBot(final Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
        this.inventory = new ArrayList<>();
        this.facts = new HashMap<>();
    }

    /**
     * Computes the scores for the adjacent cells and determines which has the best score.
     * Moves the robot to the newly found cell, consuming energy.
     * @param timestamp the timestamp of the current command
     */
    public void moveRobot(final int timestamp) {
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
        final int[] directionX = {0, 1, 0, -1};
        final int[] directionY = {1, 0, -1, 0};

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

        String output = String.format("The robot has successfully moved to position (%d, %d).",
                this.x, this.y);
        outputHandler.simulationOutput("moveRobot", output, timestamp);
    }

    /**
     * Recharges the TerraBot's battery by the specified amount.
     * While the TerraBot is charging, the entire simulation is halted.
     * @param timestamp the timestamp of the current command
     * @param commandInput the command data regarding the charging time
     */
    public void rechargeBattery(final int timestamp, final CommandInput commandInput) {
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

    /**
     * Scans an entity based on color, smell and sound.
     * @param timestamp the timestamp of the current command
     * @param commandInput the command data regarding the color, smell and sound of the entity
     */
    public void scanObject(final int timestamp, final CommandInput commandInput) {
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
                    "ERROR: Not enough energy to perform action",
                    timestamp);
            return;
        }

        String color = commandInput.getColor();
        String smell = commandInput.getSmell();
        String sound = commandInput.getSound();
        Cell[][] map = simulation.getMap();

        if (color.equals("none") && smell.equals("none") && sound.equals("none")) {
            // the entity to be scanned is Water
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
            // the entity to be scanned is a Plant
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
            // the entity to be scanned is an Animal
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

    /**
     * Adds the 'subject' of the fact as the value of the 'components' key in the TerraBot's facts
     * database.
     * @param timestamp the timestamp of the current command
     * @param commandInput the command data regarding the subject and components of the fact
     */
    public void learnFact(final int timestamp, final CommandInput commandInput) {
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
            if (item.getName().equals(components) && checkIfUnique(components, subject)) {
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

    /**
     * Improves the environment (the air or the soil) based on the improvement type given.
     * @param timestamp the timestamp of the current command
     * @param commandInput the command data regarding the improvement type and the subject name
     */
    public void improveEnvironment(final int timestamp, final CommandInput commandInput) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("improveEnvironment",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("improveEnvironment",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        final int improvementCost = 10;
        int battery = simulation.getEnergyPoints();
        if (battery - improvementCost < 0) {
            outputHandler.simulationOutput("improveEnvironment",
                    "ERROR: Not enough battery left. Cannot perform action",
                    timestamp);
            return;
        }

        String improvementType = commandInput.getImprovementType();
        String name = commandInput.getName();

        boolean factFound = switch (improvementType) {
            case "plantVegetation" -> findFact("Method to plant " + name, name);
            case "fertilizeSoil" -> findFact("Method to fertilize with " + name, name);
            case "increaseHumidity" -> findFact("Method to increase humidity.", name);
            case "increaseMoisture" -> findFact("Method to increaseMoisture", name);
            default -> false;
        };
        boolean itemFound = findItem(name);

        if (!itemFound) {
            outputHandler.simulationOutput("improveEnvironment",
                    "ERROR: Subject not yet saved. Cannot perform action",
                    timestamp);
            return;
        }
        if (!factFound) {
            outputHandler.simulationOutput("improveEnvironment",
                    "ERROR: Fact not yet saved. Cannot perform action",
                    timestamp);
            return;
        }

        simulation.setEnergyPoints(battery - improvementCost);
        Cell[][] map = simulation.getMap();
        switch (improvementType) {
            case "plantVegetation" -> {
                Air air = map[x][y].getAir();
                final double plantImprovementScore = 0.3;
                double newOxygenLevel = air.getOxygenLevel() + plantImprovementScore;
                air.setOxygenLevel(Entity.roundScore(newOxygenLevel));

                outputHandler.simulationOutput("improveEnvironment",
                        String.format("The %s was planted successfully.", name),
                        timestamp);
            }
            case "fertilizeSoil" -> {
                Soil soil = map[x][y].getSoil();
                final double soilImprovementScore = 0.3;
                double newOrganicMatter = soil.getOrganicMatter() + soilImprovementScore;
                soil.setOrganicMatter(Entity.roundScore(newOrganicMatter));

                outputHandler.simulationOutput("improveEnvironment",
                        String.format("The soil was successfully fertilized using %s", name),
                        timestamp);
            }
            case "increaseHumidity" -> {
                Air air = map[x][y].getAir();
                final double humidityImprovementScore = 0.2;
                double newHumidity = air.getHumidity() + humidityImprovementScore;
                air.setHumidity(Entity.roundScore(newHumidity));

                outputHandler.simulationOutput("improveEnvironment",
                        String.format("The humidity was successfully increased using %s", name),
                        timestamp);
            }
            case "increaseMoisture" -> {
                Soil soil = map[x][y].getSoil();
                final double  moistureImprovementScore = 0.2;
                double newWaterRetention = soil.getWaterRetention() + moistureImprovementScore;
                soil.setWaterRetention(Entity.roundScore(newWaterRetention));

                outputHandler.simulationOutput("improveEnvironment",
                        String.format("The moisture was successfully increased using %s", name),
                        timestamp);
            }
            default -> { }
        }
    }

    /**
     * Finds the fact described by the subject and the component in the TerraBot's database.
     * @param subject the subject of the searched fact
     * @param component the component of the searched fact
     * @return true if the fact was found in the TerraBot's database, false otherwise
     */
    private boolean findFact(final String subject, final String component) {
        ArrayList<String> currentFacts = facts.get(component);
        if (currentFacts == null || currentFacts.isEmpty()) {
            return false;
        }

        for (String fact : currentFacts) {
            if (fact.equals(subject)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Finds an Entity in the TerraBot's inventory.
     * @param name the name of the Entity
     * @return true if the Entity is found in the TerraBot's inventory, false otherwise
     */
    private boolean findItem(final String name) {
        for (Entity item : inventory) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether the given fact is already in the TerraBot's database
     * @param component the component of the fact
     * @param subject the subject of the fact
     * @return true if the given fact isn't found in the TerraBot's database, false otherwise
     */
    private boolean checkIfUnique(final String component, final String subject) {
        ArrayList<String> currentFacts = facts.get(component);
        if (currentFacts == null || currentFacts.isEmpty()) {
            return true;
        }

        return !currentFacts.contains(subject);
    }
}
