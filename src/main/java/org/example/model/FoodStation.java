package org.example.model;

import org.example.exceptions.OvercrowdedException;
import org.example.model.enums.BuildingType;
import org.example.model.interfaces.Servable;

public class FoodStation extends Building implements Servable {

    public FoodStation(Position position) {
        super("Food Station", 50, BuildingType.RESTAURANT, position);
    }

    @Override
    public void serve(Shorty shorty) {
        System.out.printf("Food Station serves lunch straight to the car for %s.%n", shorty.getName());
    }

    @Override
    public void enter(Shorty s) throws OvercrowdedException {
        if (getVisitors().size() >= getCapacity()) throw new OvercrowdedException(getName());
        getVisitors().add(s);
        System.out.printf("%s steps onto the open veranda of %s.%n", s.getName(), getName());
    }

    @Override
    public void exit(Shorty s) {
        getVisitors().remove(s);
        System.out.printf("%s leaves the veranda of %s.%n", s.getName(), getName());
    }
}
