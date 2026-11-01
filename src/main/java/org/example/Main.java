package org.example;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("Rovnov A.V., group 3821B1PR1");

        Elephant samson = new Elephant("Самсон", 4000.0);
        Parrot kesha = new Parrot("Кеша", 0.5);
        Penguin nils = new Penguin("Нильс", 25.0, 4);
        Mascot gosha = new Mascot("Тигрёнок Гоша", 3);

        Performer[] performers = { samson, kesha, gosha };

        System.out.println("1) " + samson.dailyFoodKg());
        System.out.println("2) " + kesha.dailyFoodKg());
        System.out.println("3) " + nils.dailyFoodKg());
        System.out.println("4) " + samson.foodReport());
        System.out.println("5) " + kesha.foodReport());

        Animal[] animals = { samson, kesha, nils };
        double totalFood = 0;
        for (Animal a : animals) {
            totalFood += a.dailyFoodKg();
        }
        System.out.println("6) " + totalFood);

        System.out.println("7.1) " + Arrays.toString(animals)); // неотсортированный массив
        Arrays.sort(animals);
        System.out.println("7.2) " + Arrays.toString(animals)); // отсортированный массив

        //общее выступление
        int totalMinutes = 0;
        for (Performer p : performers) {
            totalMinutes += p.performanceMinutes();
        }
        System.out.println("8) " + totalMinutes);

        System.out.println("9) " + gosha.performanceInfo());  // переопределённый default
        System.out.println("10) " + kesha.performanceInfo()); // унаследованный default
        System.out.println("11) " + (nils instanceof Performer));    // пингвин не участник
        System.out.println("12) " + (samson instanceof Performer));  // слон участник
        System.out.println("13) " + animals[0]);              // самый непрожорливый
        System.out.println("14) " + kesha.compareTo(samson)); // Кеша прожорливее меньше Самсона
    }
}
