package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.*;
import main.computing.map.Cell;
import main.entities.*;
import main.entities.airtypes.*;
import main.entities.animaltypes.*;
import main.entities.planttypes.Algae;
import main.entities.planttypes.Fern;
import main.entities.planttypes.Moss;
import main.entities.planttypes.FloweringPlant;
import main.entities.planttypes.GymnospermsPlant;
import main.entities.soiltypes.*;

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

                for (PairInput pairInput : soilInput.getSections()) {
                    Soil soil = switch (type) {
                        case "DesertSoil" -> new DesertSoil(name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                                salinity);
                        case "ForestSoil" -> new ForestSoil(name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                                leafLitter);
                        case "GrasslandSoil" -> new GrasslandSoil(name, mass, nitrogen, waterRetention, soilpH,
                                organicMatter, rootDensity);
                        case "SwampSoil" -> new SwampSoil(name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                                waterLogging);
                        case "TundraSoil" -> new TundraSoil(name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                                permafrostDepth);
                        default -> null;
                    };

                    map[pairInput.getX()][pairInput.getY()].setSoil(soil);
                }
            }

            for (AirInput airInput : territory.getAir()) {
                String type = airInput.getType();
                String name = airInput.getName();
                double mass = airInput.getMass();
                double humidity = airInput.getHumidity();
                double temperature = airInput.getTemperature();
                double oxygenLevel = airInput.getOxygenLevel();
                double altitude = airInput.getAltitude();
                double pollenLevel = airInput.getPollenLevel();
                double co2Level = airInput.getCo2Level();
                double iceCrystalConcentration = airInput.getIceCrystalConcentration();
                double dustParticles = airInput.getDustParticles();

                for (PairInput pairInput : airInput.getSections()) {
                    Air air = switch (type) {
                        case "DesertAir" -> new DesertAir(name, mass, humidity, temperature, oxygenLevel,
                                dustParticles);
                        case "MountainAir" -> new MontainAir(name, mass, humidity, temperature, oxygenLevel,
                                altitude);
                        case "PolarAir" -> new PolarAir(name, mass, humidity, temperature, oxygenLevel,
                                iceCrystalConcentration);
                        case "TemperateAir" -> new TemperateAir(name, mass, humidity, temperature, oxygenLevel,
                                pollenLevel);
                        case "TropicalAir" -> new TropicalAir(name, mass, humidity, temperature, oxygenLevel,
                                co2Level);
                        default -> null;
                    };

                    map[pairInput.getX()][pairInput.getY()].setAir(air);
                }
            }

            for (WaterInput waterInput : territory.getWater()) {
                String type = waterInput.getType();
                String name = waterInput.getName();
                double mass = waterInput.getMass();
                double purity = waterInput.getPurity();
                double salinity = waterInput.getSalinity();
                double turbidity = waterInput.getTurbidity();
                double contaminantIndex =  waterInput.getContaminantIndex();
                double pH = waterInput.getPH();
                boolean isFrozen = waterInput.isFrozen();

                for (PairInput pairInput : waterInput.getSections()) {
                    Water water = new Water(name, mass, purity, salinity, turbidity, contaminantIndex, pH, isFrozen);
                    map[pairInput.getX()][pairInput.getY()].setWater(water);
                }
            }

            for (PlantInput plantInput : territory.getPlants()) {
                String type = plantInput.getType();
                String name = plantInput.getName();
                double mass = plantInput.getMass();

                for (PairInput pairInput : plantInput.getSections()) {
                    Plant plant = switch (type) {
                        case "FloweringPlants" -> new FloweringPlant(name, mass);
                        case "Ferns" -> new Fern(name, mass);
                        case "Algae" -> new Algae(name, mass);
                        case "Mosses" -> new Moss(name, mass);
                        case "GymnospermsPlants" -> new GymnospermsPlant(name, mass);
                        default -> null;
                    };

                    map[pairInput.getX()][pairInput.getY()].setPlant(plant);
                }
            }

            for (AnimalInput animalInput : territory.getAnimals()) {
                String type = animalInput.getType();
                String name = animalInput.getName();
                double mass = animalInput.getMass();

                for (PairInput pairInput : animalInput.getSections()) {
                    Animal animal = switch (type) {
                        case "Carnivores" -> new Carnivores(name, mass);
                        case "Herbivores" -> new Herbivores(name, mass);
                        case "Detritivores" -> new Detritivores(name, mass);
                        case "Omnivores" -> new Omnivores(name, mass);
                        case "Parasites" -> new Parasites(name, mass);
                        default -> null;
                    };

                    map[pairInput.getX()][pairInput.getY()].setAnimal(animal);
                }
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
