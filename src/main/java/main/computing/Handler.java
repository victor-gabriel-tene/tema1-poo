package main.computing;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.InputLoader;
import fileio.CommandInput;
import main.computing.commands.Debug;
import main.computing.commands.Simulation;
import main.computing.commands.TerraBot;
import main.computing.commands.Weather;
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
        Debug debug = null;
        TerraBot terraBot = null;
        Weather weather = null;

        ArrayList<CommandInput> commands = inputHandler.getCommands();

        while (commandId < commands.size()) {
            CommandInput commandInput = commands.get(commandId);
            timestamp = commandInput.getTimestamp();

            weather.checkWeather(timestamp);

            switch (commandInput.getCommand()) {
                case "startSimulation":
                    simulation.startSimulation(timestamp);
                    debug = new Debug(simulation);
                    terraBot = new TerraBot(simulation);
                    weather = new Weather(simulation);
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
                case "rechargeBattery":
                    terraBot.rechargeBattery(timestamp, commandInput);
                    break;
                case "getEnergyStatus":
                    debug.getEnergyStatus(timestamp);
                    break;
                case "changeWeatherConditions":
                    weather.changeWeatherConditions(timestamp, commandInput);
                    break;
                case "scanObject":
                    terraBot.scanObject(timestamp, commandInput);
                    break;
                case "endSimulation":
                    simulation.endSimulation(timestamp);
                    debug = null;
                    terraBot = null;
                    weather = null;
                    break;
                default:
                    break;
            }

            commandId++;
        }
    }
}
