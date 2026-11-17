package org.example;

import java.util.ArrayList;
import java.util.List;

public final class LibraryData {

    private LibraryData() {
    }

    public static List<Book> loadJournal() {
        List<Book> journal = new ArrayList<>();
        journal.add(new Book("Фантастика", "Лем", "Солярис", 1961));
        journal.add(new Book("Проза", "Булгаков", "Мастер и Маргарита", 1967));
        journal.add(new Book("Фантастика", "Стругацкие", "Пикник на обочине", 1972));
        journal.add(new Book("Детектив", "Кристи", "Убийство в Восточном экспрессе", 1934));
        journal.add(new Book("Фантастика", "Лем", "Солярис", 1961));            // повтор
        journal.add(new Book("Проза", "Толстой", "Анна Каренина", 1877));
        journal.add(new Book("Детектив", "Конан Дойл", "Собака Баскервилей", 1902));
        journal.add(new Book("Фантастика", "Брэдбери", "451 градус по Фаренгейту", 1953));
        journal.add(new Book("Проза", "Булгаков", "Мастер и Маргарита", 1967)); // повтор
        journal.add(new Book("Детектив", "Кристи", "Загадка Эндхауза", 1934));
        return journal;
    }
}
