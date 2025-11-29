package main.computing.map;

import lombok.Getter;
import lombok.Setter;
import main.entities.Air;
import main.entities.Soil;
import main.entities.Water;
import main.entities.Plant;
import main.entities.Animal;


/**
 * Defines the structure of each map cell.
 * Contains one entity of each type:
 * - Air
 * - Soil
 * - Plant
 * - Water
 * - Animal
 */
@Getter
@Setter
public final class Cell {
    private Soil soil;
    private Air air;
    private Plant plant;
    private Animal animal;
    private Water water;
}
