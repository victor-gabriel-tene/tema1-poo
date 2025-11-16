package main.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Animal extends Entity {
    private String state;
    private double attackPossibility;

    public Animal(String type, String name, double mass) {
        super(type, name, mass);
        this.state = "hungry";
    }
}
