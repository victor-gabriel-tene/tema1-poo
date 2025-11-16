package main.computing.commands;

import lombok.Getter;
import main.computing.io.InputHandler;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;

@Getter
public class Simulation {
    private static int simulationId = 0;
    private static boolean hasStarted = false;

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    private Cell[][] map;
    private int territoryX;
    private int territoryY;
    private int energyPoints;

    public Simulation(InputHandler inputHandler, OutputHandler outputHandler) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    public boolean getState() {
        return hasStarted;
    }

    public void startSimulation(int timestamp) {
        if (hasStarted) {
            outputHandler.simulationOutput("startSimulation",
                    "ERROR: Simulation already started. Cannot perform action",
                    timestamp);
            return;
        }

        territoryX = inputHandler.loadTerritoryX(simulationId);
        territoryY = inputHandler.loadTerritoryY(simulationId);
        energyPoints = inputHandler.loadEnergyPoints(simulationId);
        map = inputHandler.loadMap(territoryX, territoryY, simulationId);
        hasStarted = true;
        simulationId++;

        outputHandler.simulationOutput("startSimulation",
                "Simulation has started.",
                timestamp);
    }

    public void endSimulation(int timestamp) {
        if (!hasStarted) {
            outputHandler.simulationOutput("endSimulation",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
        }

        territoryX = 0;
        territoryY = 0;
        energyPoints = 0;
        map = null;
        hasStarted = false;

        outputHandler.simulationOutput("endSimulation",
                "Simulation has ended.",
                timestamp);
    }
}
