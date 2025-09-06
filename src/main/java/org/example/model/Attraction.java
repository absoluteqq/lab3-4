package org.example.model;

import org.example.model.enums.AttractionType;
import org.example.model.interfaces.AttractionWork;

public abstract class Attraction extends PhysicalObject implements AttractionWork {
    private final String name;
    private final int capacity;
    private final AttractionType type;
    private boolean isWorking;

    protected Attraction(String name, int capacity, AttractionType type, Position position) {
        super(position);
        if (capacity < 0) throw new IllegalArgumentException("capacity < 0");
        this.name = name;
        this.capacity = capacity;
        this.type = type;
        this.isWorking = false;
    }

    @Override public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public AttractionType getType() { return type; }
    public boolean isWorking() { return isWorking; }

    @Override
    public void work() {
        isWorking = true;
        System.out.printf("%s '%s' starts working by the sea.%n", type, name);
    }

    @Override
    public void stop() {
        isWorking = false;
        System.out.printf("%s '%s' stops.%n", type, name);
    }
}
