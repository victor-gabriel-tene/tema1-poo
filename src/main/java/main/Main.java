package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.*;
import main.computing.map.Cell;
import main.entities.Soil;
import main.entities.soiltypes.DesertSoil;
import main.entities.soiltypes.ForestSoil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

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

            Cell[][] map = new Cell[territoryX][territoryY];

            for (SoilInput soilInput : territory.getSoil()) {
                String type = soilInput.getType();
                String name = soilInput.getName();
                double mass = soilInput.getMass();
                double nitrogen = soilInput.getNitrogen();
                double waterRetention = soilInput.getWaterRetention();
                double soilpH = soilInput.getSoilpH();
                double organicMatter = soilInput.getOrganicMatter();
                double leafLitter = soilInput.getLeafLitter();
                double waterLogging = soilInput.getWaterLogging();
                double permafrostDepth = soilInput.getPermafrostDepth();
                double rootDensity = soilInput.getRootDensity();
                double salinity = soilInput.getSalinity();
            }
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

        File outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        WRITER.writeValue(outputFile, output);
    }
}
