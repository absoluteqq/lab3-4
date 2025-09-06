package org.example.model.interfaces;

import org.example.model.Shorty;

public interface Servable {
    default void serve(Shorty shorty) {
        System.out.println("Выполняется команда \"serve\"");
    }
}
