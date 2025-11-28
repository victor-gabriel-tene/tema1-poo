package main.computing.commands;

import fileio.CommandInput;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Air;

public class Weather {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    private int desertTimestamp;
    private int mountainTimestamp;
    private int temperateTimestamp;
    private int polarTimestamp;
    private int tropicalTimestamp;

    public Weather(Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    private void updateAirQuality(String type, double airQualityModifier) {
        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        for (int x = 0; x < territoryX; x++) {
            for (int y = 0; y < territoryY; y++) {
                Air air = map[x][y].getAir();

                if (air.getType().equals(type)) {
                    double currentAirQuality = air.getAirQuality();
                    air.setAirQuality(currentAirQuality + airQualityModifier);
                    air.setToxicityAQ(air.computeToxicity());
                    air.setStorm(true);
                }
            }
        }
    }

    private void resetAirQuality(String type) {
        int territoryX = simulation.getTerritoryX();
        int territoryY = simulation.getTerritoryY();
        Cell[][] map = simulation.getMap();

        for (int x = 0; x < territoryX; x++) {
            for (int y = 0; y < territoryY; y++) {
                Air air = map[x][y].getAir();

                if (air.getType().equals(type)) {
                    air.setAirQuality(air.computeAirQuality());
                    air.setToxicityAQ(air.computeToxicity());
                    air.setStorm(false);
                }
            }
        }
    }

    public void changeWeatherConditions(int timestamp, CommandInput commandInput) {
        if (!simulation.isStarted()) {
            outputHandler.simulationOutput("changeWeatherConditions",
                    "ERROR: Simulation not started. Cannot perform action",
                    timestamp);
            return;
        }
        if (timestamp < simulation.getChargingTimestamp()) {
            outputHandler.simulationOutput("changeWeatherConditions",
                    "ERROR: Robot still charging. Cannot perform action",
                    timestamp);
            return;
        }

        String type = commandInput.getType();

        switch (type) {
            case "desertStorm":
                desertTimestamp = timestamp + 2;
                boolean desertStorm = commandInput.isDesertStorm();
                updateAirQuality("DesertAir", -(desertStorm ? 30 : 0));
                break;
            case "peopleHiking":
                mountainTimestamp = timestamp + 2;
                int numberOfHikers = commandInput.getNumberOfHikers();
                updateAirQuality("MountainAir", -(numberOfHikers * 0.1));
                break;
            case "newSeason":
                temperateTimestamp = timestamp + 2;
                String season = commandInput.getSeason();
                double seasonPenalty = season.equalsIgnoreCase("Spring") ? 15 : 0;
                updateAirQuality("TemperateAir", -seasonPenalty);
                break;
            case "polarStorm":
                polarTimestamp = timestamp + 2;
                double windSpeed = commandInput.getWindSpeed();
                updateAirQuality("PolarAir", -(windSpeed * 0.2));
                break;
            case "rainfall":
                tropicalTimestamp = timestamp + 2;
                double rainfall = commandInput.getRainfall();
                updateAirQuality("TropicalAir", rainfall * 0.3);
                break;
            default:
                outputHandler.simulationOutput("changeWeatherConditions",
                        "ERROR: The weather change does not affect the environment. Cannot perform action",
                        timestamp);
                return;
        }

        outputHandler.simulationOutput("changeWeatherConditions",
                "The weather has changed.", timestamp);
    }

    public void checkWeather(int timestamp) {
        if (timestamp >= desertTimestamp) {
            resetAirQuality("DesertAir");
        }
        if (timestamp >= mountainTimestamp) {
            resetAirQuality("MountainAir");
        }
        if (timestamp >= temperateTimestamp) {
            resetAirQuality("TemperateAir");
        }
        if (timestamp >= polarTimestamp) {
            resetAirQuality("PolarAir");
        }
        if (timestamp >= tropicalTimestamp) {
            resetAirQuality("TropicalAir");
        }
    }
}
