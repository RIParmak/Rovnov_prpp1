package org.example;

public class Elephant extends Animal implements Performer {

    public Elephant(String name, double weightKg) {
        super(name, weightKg);
    }

    @Override
    public double dailyFoodKg() {
        return getWeightKg() / 20.0;
    }

    @Override
    public int performanceMinutes() {
        return 15;
    }
}
