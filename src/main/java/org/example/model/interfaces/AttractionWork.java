package org.example.model.interfaces;

public interface AttractionWork {
    default void work() {
        System.out.println("Выполняется команда \"work\"");
    }
    default void stop() {
        System.out.println("Выполняется команда \"stop\"");
    }
}
