package main.computing.io;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import main.computing.map.Cell;
import main.entities.*;

import java.util.ArrayList;
import java.util.HashMap;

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

        ObjectNode outputNode = MAPPER.createObjectNode();

        // Soil
        Soil soil = cell.getSoil();
        if (soil != null) {
            ObjectNode soilNode = MAPPER.createObjectNode();

            soilNode.put("type", soil.getType());
            soilNode.put("name", soil.getName());
            soilNode.put("mass", soil.getMass());
            soilNode.put("nitrogen", soil.getNitrogen());
            soilNode.put("waterRetention", soil.getWaterRetention());
            soilNode.put("soilpH", soil.getSoilpH());
            soilNode.put("organicMatter", soil.getOrganicMatter());
            soilNode.put("soilQuality", soil.getSoilQuality());

            soilNode.put(soil.getSpecificPropertyName(), Double.parseDouble(soil.getSpecificPropertyValue()));

            outputNode.set("soil", soilNode);
        }

        // Plants
        Plant plant = cell.getPlant();
        if (plant != null) {
            ObjectNode plantNode = MAPPER.createObjectNode();

            plantNode.put("type", plant.getType());
            plantNode.put("name", plant.getName());
            plantNode.put("mass", plant.getMass());

            outputNode.set("plants", plantNode);
        }

        // Animals
        Animal animal = cell.getAnimal();
        if (animal != null) {
            ObjectNode animalNode = MAPPER.createObjectNode();

            animalNode.put("type", animal.getType());
            animalNode.put("name", animal.getName());
            animalNode.put("mass", animal.getMass());

            outputNode.set("animals", animalNode);
        }

        // Water
        Water water = cell.getWater();
        if (water != null) {
            ObjectNode waterNode = MAPPER.createObjectNode();

            waterNode.put("type", water.getType());
            waterNode.put("name", water.getName());
            waterNode.put("mass", water.getMass());

            outputNode.set("water", waterNode);
        }

        // Air
        Air air = cell.getAir();
        if (air != null) {
            ObjectNode airNode = MAPPER.createObjectNode();

            airNode.put("type", air.getType());
            airNode.put("name", air.getName());
            airNode.put("mass", air.getMass());
            airNode.put("humidity", air.getHumidity());
            airNode.put("temperature", air.getTemperature());
            airNode.put("oxygenLevel", air.getOxygenLevel());
            airNode.put("airQuality", air.getAirQuality());

            if (air.getType().equals("DesertAir")) {
                airNode.put(air.getSpecificPropertyName(), Boolean.parseBoolean(air.getSpecificPropertyValue()));
            } else {
                airNode.put(air.getSpecificPropertyName(), Double.parseDouble(air.getSpecificPropertyValue()));
            }

            outputNode.set("air", airNode);
        }

        rootNode.set("output", outputNode);
        rootNode.put("timestamp", timestamp);

        output.add(rootNode);
    }

    public void printMapOutput(int timestamp, int[][] entityCount, double[][] airQuality, double[][] soilQuality) {
        ObjectNode rootNode = MAPPER.createObjectNode();

        rootNode.put("command", "printMap");

        ArrayNode outputNode = MAPPER.createArrayNode();
        for (int y = 0;  y < entityCount[0].length; y++) {
            for (int x = 0;  x < entityCount.length; x++) {
                ObjectNode currentNode = MAPPER.createObjectNode();

                ArrayNode coordinatesNode = MAPPER.createArrayNode();
                coordinatesNode.add(x);
                coordinatesNode.add(y);
                currentNode.set("section", coordinatesNode);

                currentNode.put("totalNrOfObjects",  entityCount[x][y]);
                currentNode.put("airQuality", Entity.interpretQuality(airQuality[x][y]));
                currentNode.put("soilQuality", Entity.interpretQuality(soilQuality[x][y]));

                outputNode.add(currentNode);
            }
        }
        rootNode.set("output", outputNode);

        rootNode.put("timestamp", timestamp);

        output.add(rootNode);
    }

    public void knowledgeBaseOutput(int timestamp, ArrayList<Entity> inventory,
                                    HashMap<String, ArrayList<String>> knowledgeBase) {
        ObjectNode rootNode = MAPPER.createObjectNode();
        ArrayNode outputNode =  MAPPER.createArrayNode();

        for (Entity entity : inventory) {
            ObjectNode currentNode = MAPPER.createObjectNode();

            ArrayList<String> currentFacts =  knowledgeBase.get(entity.getName());
            if (currentFacts == null) {
                continue;
            }

            ArrayNode factsNode = MAPPER.createArrayNode();
            for (String fact : currentFacts) {
                factsNode.add(fact);
            }

            currentNode.put("topic", entity.getName());
            currentNode.set("facts", factsNode);
            outputNode.add(currentNode);
        }

        rootNode.put("command", "printKnowledgeBase");
        rootNode.set("output", outputNode);
        rootNode.put("timestamp", timestamp);

        output.add(rootNode);
    }
}
