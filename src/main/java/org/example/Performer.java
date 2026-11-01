package org.example;

public interface Performer {

    int performanceMinutes();

    default String performanceInfo() {
        return "Выступает " + performanceMinutes() + " мин";
    }
}
