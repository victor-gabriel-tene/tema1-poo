package main.computing.io;

import fileio.*;
import lombok.Getter;
import main.computing.map.Cell;
import main.entities.*;
import main.entities.airtypes.*;
import main.entities.animaltypes.*;
import main.entities.planttypes.*;
import main.entities.soiltypes.*;

import java.util.ArrayList;

@Getter
public class InputHandler {
    private final ArrayList<SimulationInput> simulations;
    private final ArrayList<CommandInput> commands;

    public InputHandler(InputLoader inputLoader) {
        this.simulations = inputLoader.getSimulations();;
        this.commands = inputLoader.getCommands();
    }

    public int loadTerritoryX(int simulationId) {
        SimulationInput simulationInput = simulations.get(simulationId);
        final String[] territoryDim = simulationInput.getTerritoryDim().split("x");
        return Integer.parseInt(territoryDim[0]);
    }

    public int loadTerritoryY(int simulationId) {
        SimulationInput simulationInput = simulations.get(simulationId);
        final String[] territoryDim = simulationInput.getTerritoryDim().split("x");
        return Integer.parseInt(territoryDim[1]);
    }

    public int loadEnergyPoints(int simulationId) {
        SimulationInput simulationInput = simulations.get(simulationId);
        return simulationInput.getEnergyPoints();
    }

    public Cell[][] loadMap(int territoryX, int territoryY, int simulationId) {
        SimulationInput simulationInput = simulations.get(simulationId);
        TerritorySectionParamsInput territory = simulationInput.getTerritorySectionParams();

        Cell[][] map = new Cell[territoryX][territoryY];
        for (int i = 0; i < territoryX; i++) {
            for (int j = 0; j < territoryY; j++) {
                map[i][j] = new Cell();
            }
        }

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
                    case "DesertSoil" -> new DesertSoil(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                            salinity);
                    case "ForestSoil" -> new ForestSoil(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                            leafLitter);
                    case "GrasslandSoil" -> new GrasslandSoil(type, name, mass, nitrogen, waterRetention, soilpH,
                            organicMatter, rootDensity);
                    case "SwampSoil" -> new SwampSoil(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter,
                            waterLogging);
                    case "TundraSoil" -> new TundraSoil(type, name, mass, nitrogen, waterRetention, soilpH, organicMatter,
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
                    case "DesertAir" -> new DesertAir(type, name, mass, humidity, temperature, oxygenLevel,
                            dustParticles);
                    case "MountainAir" -> new MontainAir(type, name, mass, humidity, temperature, oxygenLevel,
                            altitude);
                    case "PolarAir" -> new PolarAir(type, name, mass, humidity, temperature, oxygenLevel,
                            iceCrystalConcentration);
                    case "TemperateAir" -> new TemperateAir(type, name, mass, humidity, temperature, oxygenLevel,
                            pollenLevel);
                    case "TropicalAir" -> new TropicalAir(type, name, mass, humidity, temperature, oxygenLevel,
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
                Water water = new Water(type, name, mass, purity, salinity, turbidity, contaminantIndex, pH, isFrozen);
                map[pairInput.getX()][pairInput.getY()].setWater(water);
            }
        }

        for (PlantInput plantInput : territory.getPlants()) {
            String type = plantInput.getType();
            String name = plantInput.getName();
            double mass = plantInput.getMass();

            for (PairInput pairInput : plantInput.getSections()) {
                Plant plant = switch (type) {
                    case "FloweringPlants" -> new FloweringPlant(type, name, mass);
                    case "Ferns" -> new Fern(type, name, mass);
                    case "Algae" -> new Algae(type, name, mass);
                    case "Mosses" -> new Moss(type, name, mass);
                    case "GymnospermsPlants" -> new GymnospermsPlant(type, name, mass);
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
                    case "Carnivores" -> new Carnivores(type, name, mass);
                    case "Herbivores" -> new Herbivores(type, name, mass);
                    case "Detritivores" -> new Detritivores(type, name, mass);
                    case "Omnivores" -> new Omnivores(type, name, mass);
                    case "Parasites" -> new Parasites(type, name, mass);
                    default -> null;
                };

                map[pairInput.getX()][pairInput.getY()].setAnimal(animal);
            }
        }

        return map;
    }
}
