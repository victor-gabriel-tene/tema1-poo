package main.computing;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.InputLoader;
import fileio.CommandInput;
import main.computing.commands.Debug;
import main.computing.commands.Simulation;
import main.computing.commands.TerraBot;
import main.computing.io.InputHandler;
import main.computing.io.OutputHandler;

import java.util.ArrayList;

public final class Handler {
    private final InputLoader inputLoader;
    private final ArrayNode output;

    public Handler(final InputLoader inputLoader, final ArrayNode output) {
        this.inputLoader = inputLoader;
        this.output = output;
    }

    public void run() {
        InputHandler inputHandler = new InputHandler(inputLoader);
        OutputHandler outputHandler = new OutputHandler(output);

        int timestamp = 1;
        int commandId = 0;

        Simulation simulation = new Simulation(inputHandler, outputHandler);
        Debug debug = new Debug(simulation);
        TerraBot terraBot = new TerraBot(simulation);

        ArrayList<CommandInput> commands = inputHandler.getCommands();

        while (timestamp <= commands.getLast().getTimestamp()) {
            if (commandId < commands.size()) {
                CommandInput commandInput = commands.get(commandId);

                if (timestamp == commandInput.getTimestamp()) {
                    switch (commandInput.getCommand()) {
                        case "startSimulation":
                            simulation.startSimulation(timestamp);
                            break;
                        case "printEnvConditions":
                            debug.printEnvConditions(timestamp, terraBot.getX(), terraBot.getY());
                            break;
                        case "printMap":
                            debug.printMap(timestamp);
                            break;
                        case "moveRobot":
                            terraBot.moveRobot(timestamp);
                            break;
                        case "endSimulation":
                            simulation.endSimulation(timestamp);
                            break;
                        default:
                            break;
                    }

                    commandId++;
                }
            }

            timestamp++;
        }
    }
}
