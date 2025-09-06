package org.example.model;

import org.example.exceptions.OvercrowdedException;
import org.example.model.enums.BuildingType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Building extends PhysicalObject {
    private final String name;
    private final int capacity;
    private final BuildingType type;
    private final List<Shorty> visitors = new ArrayList<>();

    protected Building(String name, int capacity, BuildingType type, Position position) {
        super(position);
        if (capacity < 0) throw new IllegalArgumentException("capacity < 0");
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
        this.type = Objects.requireNonNull(type);
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public BuildingType getType() { return type; }
    public List<Shorty> getVisitors() { return visitors; }

    public void enter(Shorty s) throws OvercrowdedException {
        System.out.println("Command completed: \"enter\"");
        if (visitors.size() >= capacity) throw new OvercrowdedException(getName());
        visitors.add(s);
    }

    public void exit(Shorty s) {
        System.out.println("Command completed: \"exit\"");
        visitors.remove(s);
    }
}
