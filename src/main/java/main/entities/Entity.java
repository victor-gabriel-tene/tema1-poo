package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Entity {
    private String name;
    private double mass;

    public Entity(String name, double mass) {
        this.name = name;
        this.mass = mass;
    }
}
