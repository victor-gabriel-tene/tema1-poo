package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Entity {
    private String name;
    private double mass;
    private int x;
    private int y;

    public Entity(String name, double mass, int x, int y) {
        this.name = name;
        this.mass = mass;
        this.x = x;
        this.y = y;
    }
}
