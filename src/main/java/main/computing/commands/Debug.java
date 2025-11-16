package main.computing.commands;

import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.*;

public class Debug {
    private final OutputHandler outputHandler;

    public Debug(OutputHandler outputHandler) {
        this.outputHandler = outputHandler;
    }

    public void printEnvConditions(int timestamp, Cell[][] map, int x, int y) {
        outputHandler.printEnvConditionsOutput(timestamp, map[x][y]);
    }
}
