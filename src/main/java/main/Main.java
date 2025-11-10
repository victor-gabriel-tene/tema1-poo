package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import fileio.InputLoader;
import fileio.SimulationInput;
import fileio.TerritorySectionParamsInput;
import main.entities.Plant;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * The entry point to this homework. It runs the checker that tests your implementation.
 */
public final class Main {

    private Main() {
    }

    private static final ObjectMapper MAPPER = new ObjectMapper();
    public static final ObjectWriter WRITER = MAPPER.writer().withDefaultPrettyPrinter();

    /**
     * @param inputPath input file path
     * @param outputPath output file path
     * @throws IOException when files cannot be loaded.
     */
    public static void action(final String inputPath,
                              final String outputPath) throws IOException {

        InputLoader inputLoader = new InputLoader(inputPath);
        ArrayNode output = MAPPER.createArrayNode();

        /*
         * TODO Implement your function here
         *
         * How to add output to the output array?
         * There are multiple ways to do this, here is one example:
         *
         *
         * ObjectNode objectNode = MAPPER.createObjectNode();
         * objectNode.put("field_name", "field_value");
         *
         * ArrayNode arrayNode = MAPPER.createArrayNode();
         * arrayNode.add(objectNode);
         *
         * output.add(arrayNode);
         * output.add(objectNode);
         *
         */


        ArrayList<SimulationInput> simulations = inputLoader.getSimulations();
        ArrayList<CommandInput> commands = inputLoader.getCommands();

        for (SimulationInput simulation : simulations) {
            final String[] territoryDim = simulation.getTerritoryDim().split("x");
            final int territoryX = Integer.parseInt(territoryDim[0]);
            final int territoryY = Integer.parseInt(territoryDim[1]);

            int energyPoints = simulation.getEnergyPoints();
            TerritorySectionParamsInput territory = simulation.getTerritorySectionParams();
        }

        for (CommandInput command : commands) {
            final String currentCommand = command.getCommand();
            final int timestamp = command.getTimestamp();

            switch (currentCommand) {
                case "startSimulation":
                    break;
                case "endSimulation":
                    break;
                default:
                    break;
            }
        }

        Plant plant = new Flow("salut", 3.4, 1, 2);


        File outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        WRITER.writeValue(outputFile, output);
    }
}
