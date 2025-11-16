package main.computing.io;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import static main.Main.MAPPER;

public class OutputHandler {
    private ArrayNode output;

    public OutputHandler(ArrayNode output) {
        this.output = output;
    }

    public void createObjectNode();

    public void simulationOutput(String command, String message, int timestamp) {
        ObjectNode objectNode = MAPPER.createObjectNode();

        objectNode.put("command", command);
        objectNode.put("message", message);
        objectNode.put("timestamp", timestamp);

        output.add(objectNode);
    }

    public void printEnvConditionsOutput(String command, String message, int timestamp) {
        ObjectNode objectNode = MAPPER.createObjectNode();
    }
}
