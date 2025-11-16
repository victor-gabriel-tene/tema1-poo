package main.computing.commands;

import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Soil;

public class Debug {
    private final OutputHandler outputHandler;

    public Debug(OutputHandler outputHandler) {
        this.outputHandler = outputHandler;
    }

    public void printEnvConditions(Cell[][] map, int x, int y) {
        Cell cell = map[x][y];
        Soil soil = cell.getSoil();
    }
}
