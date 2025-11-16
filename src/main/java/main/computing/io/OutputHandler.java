package main.computing.io;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import main.computing.map.Cell;

import static main.Main.MAPPER;

public class OutputHandler {
    private ArrayNode output;

    public OutputHandler(ArrayNode output) {
        this.output = output;
    }

    public void simulationOutput(String command, String message, int timestamp) {
        ObjectNode objectNode = MAPPER.createObjectNode();

        objectNode.put("command", command);
        objectNode.put("message", message);
        objectNode.put("timestamp", timestamp);

        output.add(objectNode);
    }

    public void printEnvConditionsOutput(int timestamp, Cell cell) {
        ObjectNode rootNode = MAPPER.createObjectNode();

        rootNode.put("command", "printEnvConditions");

        ObjectNode envNode = MAPPER.createObjectNode();

        ObjectNode soilNode = MAPPER.createObjectNode();
        //soilNode.put("type", cell.getSoil());
        soilNode.put("name", cell.getSoil().getName());
        soilNode.put("mass", cell.getSoil().getMass());
        soilNode.put("nitrogen", cell.getSoil().getNitrogen());
        soilNode.put("waterRetention", cell.getSoil().getWaterRetention());
        soilNode.put("soilpH", cell.getSoil().getSoilpH());
        soilNode.put("organicMatter", cell.getSoil().getOrganicMatter());
        soilNode.put("soilQuality", cell.getSoil().getSoilQuality());
        //soilNode.put()
        envNode.set("soil", soilNode);

        rootNode.put("timestamp", timestamp);
    }
}
