package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Animal extends Entity {
    private String state;
    private double attackPossibility;

    public Animal(String name, double mass, int x, int y) {
        super(name, mass, x, y);
        this.state = "hungry";
    }
}
