package main.computing.commands;

import fileio.CommandInput;
import main.computing.io.OutputHandler;
import main.computing.map.Cell;
import main.entities.Air;

/**
 * Manages the weather conditions and any changes regarding them.
 */
public final class Weather {
    private final Simulation simulation;
    private final OutputHandler outputHandler;

    private int desertTimestamp;
    private int mountainTimestamp;
    private int temperateTimestamp;
    private int polarTimestamp;
    private int tropicalTimestamp;

    public Weather(final Simulation simulation) {
        this.simulation = simulation;
        this.outputHandler = simulation.getOutputHandler();
    }

    /**
     * Updates the air quality using the modifier for all cells that have the specified air type
     * @param type the air type of the cells that are to be updated
     * @param airQualityModifier the value to be added to the current air quality of the cells
     */
    private void updateAirQuality(final String type, final double airQualityModifier) {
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

    /**
     * Recalculates the air quality using the basic formula for all cells that have the specified
     * air type
     * @param type the air type of the cells that are to be updated
     */
    private void resetAirQuality(final String type) {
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

    /**
     * Changes the air quality of cells based on the type of storm happening.
     * @param timestamp the timestamp of the current command
     * @param commandInput the command data
     */
    public void changeWeatherConditions(final int timestamp, final CommandInput commandInput) {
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
                final int desertStormValue = 30;
                updateAirQuality("DesertAir", -(desertStorm ? desertStormValue : 0));
                break;
            case "peopleHiking":
                mountainTimestamp = timestamp + 2;
                int numberOfHikers = commandInput.getNumberOfHikers();
                final double mountainStormValue = 0.1;
                updateAirQuality("MountainAir", -(numberOfHikers * mountainStormValue));
                break;
            case "newSeason":
                temperateTimestamp = timestamp + 2;
                String season = commandInput.getSeason();
                final int temperateStormValue = 15;
                double seasonPenalty = season.equalsIgnoreCase("Spring") ? temperateStormValue : 0;
                updateAirQuality("TemperateAir", -seasonPenalty);
                break;
            case "polarStorm":
                polarTimestamp = timestamp + 2;
                double windSpeed = commandInput.getWindSpeed();
                final double polarStormValue = 0.2;
                updateAirQuality("PolarAir", -(windSpeed * polarStormValue));
                break;
            case "rainfall":
                tropicalTimestamp = timestamp + 2;
                double rainfall = commandInput.getRainfall();
                final double tropicalStormValue = 0.3;
                updateAirQuality("TropicalAir", rainfall * tropicalStormValue);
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

    /**
     * Checks whether the storm has finished and resets the air quality of the cells that were
     * affected by the storm.
     * @param timestamp the timestamp of the current weather interaction
     */
    public void checkWeather(final int timestamp) {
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
