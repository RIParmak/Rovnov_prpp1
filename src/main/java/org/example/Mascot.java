package org.example;

public class Mascot implements Performer {

    private final String title;
    private final int minutes;

    public Mascot(String title, int minutes) {
        this.title = title;
        this.minutes = minutes;
    }

    public String getTitle() {
        return title;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public int performanceMinutes() {
        return minutes;
    }

    @Override
    public String performanceInfo() {
        return "Ростовая кукла " + title + ": " + minutes + " мин без перерыва";
    }

    @Override
    public String toString() {
        return performanceInfo();
    }
}
