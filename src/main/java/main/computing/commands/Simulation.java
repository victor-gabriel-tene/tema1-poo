package main.computing.commands;

import lombok.Getter;
import lombok.Setter;
import main.computing.io.InputHandler;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;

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

    public boolean hasStarted() {
        return started;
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
}
