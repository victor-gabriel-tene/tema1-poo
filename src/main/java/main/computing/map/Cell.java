package main.computing.map;

import lombok.Getter;
import lombok.Setter;
import main.entities.*;

@Getter
@Setter
public final class Cell {
    private Soil soil;
    private Air air;
    private Plant plant;
    private Animal animal;
    private Water water;
}
