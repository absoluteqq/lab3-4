package org.example.model;

import java.util.Objects;

public abstract class PhysicalObject {
    private Position position;

    protected PhysicalObject(Position position) {
        this.position = Objects.requireNonNull(position);
    }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = Objects.requireNonNull(position); }

    public abstract String getName();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PhysicalObject that)) return false;
        return Objects.equals(getName(), that.getName()) &&
                Objects.equals(position, that.position);
    }

    @Override
    public int hashCode() { return Objects.hash(getName(), position); }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + getName() + "', position=" + position + "}";
    }
}
