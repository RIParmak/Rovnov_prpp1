package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryTest {

    // Исходные данные: десять записей в порядке таблицы, повтор — точная копия записи
    @Test
    void journalHasTenRecords() {
        List<Book> journal = LibraryData.loadJournal();
        assertEquals(10, journal.size());
        assertEquals(new Book("Фантастика", "Лем", "Солярис", 1961), journal.get(4));
        assertEquals("Загадка Эндхауза", journal.get(9).getTitle());
    }

    // Равенство книг задаётся автором и названием; год и жанр на него не влияют
    @Test
    void equalityUsesAuthorAndTitle() {
        Book original = new Book("Фантастика", "Лем", "Солярис", 1961);
        assertEquals(original, new Book("Проза", "Лем", "Солярис", 1999));
        assertNotEquals(original, new Book("Фантастика", "Лем", "Пикник на обочине", 1961));
        assertNotEquals(original, new Book("Фантастика", "Стругацкие", "Солярис", 1961));
    }

    // hashCode согласован с equals: одинаковые книги дают одинаковый хеш
    @Test
    void hashCodeMatchesEquals() {
        Book original = new Book("Фантастика", "Лем", "Солярис", 1961);
        Book same = new Book("Проза", "Лем", "Солярис", 1999);
        assertEquals(original.hashCode(), same.hashCode());
    }

    // LinkedHashSet отбрасывает два повтора и сохраняет порядок первого появления
    @Test
    void uniqueBooksKeepFirstOccurrenceOrder() {
        List<Book> unique = Main.uniqueBooks(LibraryData.loadJournal());
        assertEquals(8, unique.size());
        assertEquals("Солярис", unique.get(0).getTitle());
        assertEquals("Загадка Эндхауза", unique.get(7).getTitle());
    }

    // Группировка: ключи-жанры упорядочены по алфавиту, размеры групп 3-2-3
    @Test
    void genreGroupsSortedAlphabetically() {
        Map<String, List<Book>> byGenre = Main.groupByGenre(Main.uniqueBooks(LibraryData.loadJournal()));
        assertEquals(3, byGenre.size());
        assertEquals(List.of("Детектив", "Проза", "Фантастика"), List.copyOf(byGenre.keySet()));
        assertEquals(3, byGenre.get("Детектив").size());
        assertEquals(2, byGenre.get("Проза").size());
        assertEquals(3, byGenre.get("Фантастика").size());
    }

    // Составной компаратор: при равном годе (1934) книги Кристи выстраиваются по названию
    @Test
    void chronologySortedByYearAuthorTitle() {
        List<Book> sorted = Main.sortByYearAuthorTitle(Main.uniqueBooks(LibraryData.loadJournal()));
        assertEquals(8, sorted.size());
        assertEquals("Анна Каренина", sorted.get(0).getTitle());
        assertEquals("Загадка Эндхауза", sorted.get(2).getTitle());
        assertEquals("Убийство в Восточном экспрессе", sorted.get(3).getTitle());
        assertEquals("Пикник на обочине", sorted.get(7).getTitle());
    }

    // Крайние значения по году: 1877 и 1972
    @Test
    void minMaxFindOldestAndNewest() {
        List<Book> unique = Main.uniqueBooks(LibraryData.loadJournal());
        Comparator<Book> byYear = Comparator.comparingInt(Book::getYear);
        assertEquals("Анна Каренина", Collections.min(unique, byYear).getTitle());
        assertEquals(1877, Collections.min(unique, byYear).getYear());
        assertEquals("Пикник на обочине", Collections.max(unique, byYear).getTitle());
        assertEquals(1972, Collections.max(unique, byYear).getYear());
    }

    // Collections.frequency находит оба вхождения автора «Кристи»
    @Test
    void kristiBooksCountedTwice() {
        List<Book> unique = Main.uniqueBooks(LibraryData.loadJournal());
        assertEquals(2, Main.countAuthor(unique, "Кристи"));
        assertEquals(0, Main.countAuthor(unique, "Чехов"));
    }

    // Защищённый список запрещает добавление: UnsupportedOperationException
    @Test
    void unmodifiableListRejectsAdding() {
        List<Book> protectedList = Collections.unmodifiableList(Main.uniqueBooks(LibraryData.loadJournal()));
        assertThrows(UnsupportedOperationException.class,
                () -> protectedList.add(new Book("Проза", "Чехов", "Вишнёвый сад", 1904)));
    }

    // removeIf убирает четыре издания до 1950 года, merge собирает счётчики по авторам
    @Test
    void writeOffRemovesOldEditionsAndCountsAuthors() {
        List<Book> remaining = new ArrayList<>(Main.uniqueBooks(LibraryData.loadJournal()));
        remaining.removeIf(book -> book.getYear() < 1950);
        assertEquals(4, remaining.size());

        Map<String, Integer> byAuthor = Main.countByAuthor(remaining);
        assertEquals(Map.of("Брэдбери", 1, "Булгаков", 1, "Лем", 1, "Стругацкие", 1), byAuthor);
        assertEquals(List.of("Брэдбери", "Булгаков", "Лем", "Стругацкие"), List.copyOf(byAuthor.keySet()));
    }
}
