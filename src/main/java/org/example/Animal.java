package org.example;

public abstract class Animal implements Comparable<Animal> {
    private final String name;
    private final double weightKg;

    public Animal(String name, double weightKg) {
        this.name = name;
        this.weightKg = weightKg;
    }

    public String getName() {
        return name;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public abstract double dailyFoodKg();

    public String foodReport() {
        return name + ", " + weightKg + " кг, корм " + dailyFoodKg() + " кг/сут";
    }

    @Override
    public int compareTo(Animal other) {
        int byFood = Double.compare(this.dailyFoodKg(), other.dailyFoodKg());
        if (byFood != 0) {
            return byFood;
        }
        return this.name.compareTo(other.name); // устойчивый запасной критерий
    }

    @Override
    public String toString() {
        return name + "/" + dailyFoodKg();
    }
}
