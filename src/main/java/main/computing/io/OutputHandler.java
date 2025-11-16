package main.computing.io;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import main.computing.map.Cell;
import main.entities.*;

import static main.Main.MAPPER;

public class OutputHandler {
    private ArrayNode output;

    public OutputHandler(ArrayNode output) {
        this.output = output;
    }

    public void simulationOutput(String command, String message, int timestamp) {
        ObjectNode rootNode = MAPPER.createObjectNode();

        rootNode.put("command", command);
        rootNode.put("message", message);
        rootNode.put("timestamp", timestamp);

        output.add(rootNode);
    }

    public void printEnvConditionsOutput(int timestamp, Cell cell) {
        ObjectNode rootNode = MAPPER.createObjectNode();

        rootNode.put("command", "printEnvConditions");

        ObjectNode envNode = MAPPER.createObjectNode();

        // Soil
        ObjectNode soilNode = MAPPER.createObjectNode();
        Soil soil = cell.getSoil();
        soilNode.put("type", soil.getType());
        soilNode.put("name", soil.getName());
        soilNode.put("mass", soil.getMass());
        soilNode.put("nitrogen", soil.getNitrogen());
        soilNode.put("waterRetention", soil.getWaterRetention());
        soilNode.put("soilpH", soil.getSoilpH());
        soilNode.put("organicMatter", soil.getOrganicMatter());
        soilNode.put("soilQuality", soil.getSoilQuality());
        soilNode.put(soil.getSpecificPropertyName(), Double.parseDouble(soil.getSpecificPropertyValue()));
        envNode.set("soil", soilNode);

        // Plants
        ObjectNode plantNode = MAPPER.createObjectNode();
        Plant plant = cell.getPlant();
        plantNode.put("type", plant.getType());
        plantNode.put("name", plant.getName());
        plantNode.put("mass", plant.getMass());
        envNode.set("plant", plantNode);

        // Animals
        ObjectNode animalNode = MAPPER.createObjectNode();
        Animal animal = cell.getAnimal();
        animalNode.put("type", animal.getType());
        animalNode.put("name", animal.getName());
        animalNode.put("mass", animal.getMass());
        envNode.set("animal", animalNode);

        // Water
        ObjectNode waterNode = MAPPER.createObjectNode();
        Water water = cell.getWater();
        waterNode.put("type", water.getType());
        waterNode.put("name", water.getName());
        waterNode.put("mass", water.getMass());
        envNode.set("water", waterNode);

        // Air
        ObjectNode airNode = MAPPER.createObjectNode();
        Air air = cell.getAir();
        airNode.put("type", air.getType());
        airNode.put("name", air.getName());
        airNode.put("mass", air.getMass());
        airNode.put("humidity", air.getHumidity());
        airNode.put("temperature", air.getTemperature());
        airNode.put("oxygenLevel", air.getOxygenLevel());
        airNode.put("airQuality", air.getAirQuality());
        airNode.put(air.getSpecificPropertyName(), Double.parseDouble(air.getSpecificPropertyValue()));
        envNode.set("air", airNode);

        rootNode.set("output", envNode);
        rootNode.put("timestamp", timestamp);

        output.add(rootNode);
    }
}
