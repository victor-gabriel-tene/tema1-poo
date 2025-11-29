package main.computing.commands;

import lombok.Getter;
import lombok.Setter;
import main.computing.io.InputHandler;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;

/**
 * Stores the data for the current simulation.
 * Manages the lifecycle of the current simulation from initialization to termination.
 */
@Getter
@Setter
public final class Simulation {
    private int simulationId = 0;
    private boolean started = false;

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    private Cell[][] map;
    private int territoryX;
    private int territoryY;
    private int energyPoints;
    private int chargingTimestamp;

    public Simulation(final InputHandler inputHandler, final OutputHandler outputHandler) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    /**
     * Starts the simulation by loading the necessary data
     * @param timestamp the timestamp of the command
     */
    public void startSimulation(final int timestamp) {
        if (started) {
            outputHandler.simulationOutput("startSimulation",
                    "ERROR: Simulation already started. Cannot perform action",
                    timestamp);
            return;
        }

        // loads the data into the current simulation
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

    /**
     * Ends the simulation by resetting the data back to default
     * @param timestamp the timestamp of the current command
     */
    public void endSimulation(final int timestamp) {
        if (!started) {
            outputHandler.simulationOutput("endSimulation",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }

        // resets the data of the current simulation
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

    /**
     * Checks whether a cell is inside the map
     * @param x x-coordinate of the cell
     * @param y y-coordinate of the cell
     * @param size1 the map length
     * @param size2 the map width
     * @return true if the cell is inside the map, false otherwise
     */
    public static boolean isInsideMap(final int x, final int y,
                                       final int size1, final int size2) {
        return x >= 0 && y >= 0 && x < size1 && y < size2;
    }
}
