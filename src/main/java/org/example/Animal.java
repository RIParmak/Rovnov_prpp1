package org.example;
/*
Базовый класс Animal объявлен абстрактным, потому что животное вообще — это не конкретный объект,
поэтому готовую реализацию dailyFoodKg() в базовом классе написать невозможно.
Абстрактность запрещает создавать бессмысленный объект Animal и заставляет каждого наследника определить свою формулу корма,
при этом общее состояние (имя, вес) и готовый метод foodReport(), вызывающий абстрактный метод, наследуются всеми видами без дублирования кода.

Контракт участия в программе (Performer) вынесен в интерфейс, а не в базовый класс, потому что умение "выступать" — свойство не всех животных:
пингвин в программе не участвует, а ростовая кукла вообще не является животным и не может наследовать Animal.
Интерфейс позволяет объединить в одном массиве слона, попугая и куклу, не связывая их наследованием.
 */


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
