package org.example;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class Test {

    // Рацион слона
    @org.junit.jupiter.api.Test
    void elephantDailyFood() {
        Elephant samson = new Elephant("Самсон", 4000.0);
        assertEquals(200.0, samson.dailyFoodKg());
    }

    // Рацион попугая
    @org.junit.jupiter.api.Test
    void parrotDailyFood() {
        Parrot kesha = new Parrot("Кеша", 0.5);
        assertEquals(0.25, kesha.dailyFoodKg());
    }

    // Рацион пингвина
    @org.junit.jupiter.api.Test
    void penguinDailyFood() {
        Penguin nils = new Penguin("Нильс", 25.0, 4);
        assertEquals(1.5 + 0.5 * 4, nils.dailyFoodKg());
    }

    //Слон и попугай в программе участвуют и реализуют Performer
    @org.junit.jupiter.api.Test
    void animalsImplementPerformer() {
        assertTrue(new Elephant("Самсон", 4000.0) instanceof Performer);
        assertTrue(new Parrot("Кеша", 0.5) instanceof Performer);
    }

    // Пингвин в программе не участвует, поэтому интерфейс Performer не реализует
    @org.junit.jupiter.api.Test
    void penguinNotPerformer() {
        assertFalse(new Penguin("Нильс", 25.0, 4) instanceof Performer);
    }

    //Слон и попугай не переопределяют default-метод и наследуют его из интерфейса
    @org.junit.jupiter.api.Test
    void defaultPerformanceInfo() {
        assertEquals("Выступает 15 мин", new Elephant("Самсон", 4000.0).performanceInfo());
        assertEquals("Выступает 10 мин", new Parrot("Кеша", 0.5).performanceInfo());
    }

    // Ростовая кукла — класс со стороны: минуты заданы конструктором, а default-метод афиши переопределён своим текстом
    @org.junit.jupiter.api.Test
    void mascotOverridesPerformanceInfo() {
        Mascot gosha = new Mascot("Тигрёнок Гоша", 3);
        assertEquals(3, gosha.performanceMinutes());
        assertEquals("Ростовая кукла Тигрёнок Гоша: 3 мин без перерыва", gosha.performanceInfo());
    }

    // Arrays.sort укладывает животных по возрастанию прожорливости: Кеша, Нильс, Самсон
    @org.junit.jupiter.api.Test
    void animalsSortedByAppetite() {
        Animal[] animals = {
                new Elephant("Самсон", 4000.0),   // 200 кг
                new Parrot("Кеша", 0.5),          // 0,25 кг
                new Penguin("Нильс", 25.0, 4)     // 3,5 кг
        };
        Arrays.sort(animals);
        assertEquals("Кеша", animals[0].getName());
        assertEquals("Нильс", animals[1].getName());
        assertEquals("Самсон", animals[2].getName());
    }

    // compareTo даёт правильные знаки: −1 для менее прожорливого, + для более, 0 при равном рационе
    @org.junit.jupiter.api.Test
    void compareToSigns() {
        Animal elephant = new Elephant("Самсон", 4000.0);
        Animal parrot = new Parrot("Кеша", 0.5);
        assertTrue(parrot.compareTo(elephant) < 0);
        assertTrue(elephant.compareTo(parrot) > 0);
        assertEquals(0, parrot.compareTo(new Parrot("Кеша", 9.9)));
    }

    // Метод foodReport()
    @org.junit.jupiter.api.Test
    void foodReportUsesAbstractMethod() {
        assertEquals("Нильс, 25.0 кг, корм 3.5 кг/сут", new Penguin("Нильс", 25.0, 4).foodReport());
    }
}
