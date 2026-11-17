package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;


public class Main {

    public static void main(String[] args) {
        System.out.println("Rovnov A. V., group 3825B1PRpp1");

        List<Book> journal = LibraryData.loadJournal();
        List<Book> unique = uniqueBooks(journal);

        System.out.println("1) Записей в журнале: " + journal.size());


        System.out.println("2) Уникальных книг: " + unique.size()
                + "; повторов отброшено: " + (journal.size() - unique.size()));

        Map<String, List<Book>> byGenre = groupByGenre(unique);
        System.out.println("3) Жанров: " + byGenre.size());
        for (Map.Entry<String, List<Book>> group : byGenre.entrySet()) {
            List<String> titles = new ArrayList<>();
            for (Book book : group.getValue()) {
                titles.add(book.getTitle());
            }
            System.out.println("   " + group.getKey() + " (" + titles.size() + "): "
                    + String.join(", ", titles));
        }

        System.out.println("4) Хронология:");
        for (Book book : sortByYearAuthorTitle(unique)) {
            System.out.println("   " + book.getYear() + "  " + book.getAuthor() + " — " + book.getTitle());
        }

        Comparator<Book> byYear = Comparator.comparingInt(Book::getYear);
        System.out.println("5) Самая старая: " + Collections.min(unique, byYear));
        System.out.println("   Самая новая:  " + Collections.max(unique, byYear));

        System.out.println("6) Книг Кристи в зале: " + countAuthor(unique, "Кристи"));

        List<Book> protectedList = Collections.unmodifiableList(unique);
        try {
            protectedList.add(new Book("Проза", "Чехов", "Вишнёвый сад", 1904));
        } catch (UnsupportedOperationException e) {
            System.out.println("7) Попытка добавить в защищённый список: " + e.getClass().getSimpleName());
        }

        List<Book> remaining = new ArrayList<>(unique);
        int beforeWriteOff = remaining.size();
        remaining.removeIf(book -> book.getYear() < 1950);
        System.out.println("8) Издано до 1950 года — убрано: " + (beforeWriteOff - remaining.size())
                + "; осталось: " + remaining.size());

        System.out.println("9) Осталось по авторам: " + countByAuthor(remaining));
    }

    static List<Book> uniqueBooks(List<Book> journal) {
        return new ArrayList<>(new LinkedHashSet<>(journal));
    }

    static Map<String, List<Book>> groupByGenre(List<Book> books) {
        Map<String, List<Book>> byGenre = new TreeMap<>();
        for (Book book : books) {
            byGenre.computeIfAbsent(book.getGenre(), k -> new ArrayList<>()).add(book);
        }
        return byGenre;
    }

    static List<Book> sortByYearAuthorTitle(List<Book> books) {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparingInt(Book::getYear)
                .thenComparing(Book::getAuthor)
                .thenComparing(Book::getTitle));
        return sorted;
    }

    static int countAuthor(List<Book> books, String author) {
        List<String> authors = new ArrayList<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return Collections.frequency(authors, author);
    }
    
    static Map<String, Integer> countByAuthor(List<Book> books) {
        Map<String, Integer> counts = new TreeMap<>();
        for (Book book : books) {
            counts.merge(book.getAuthor(), 1, Integer::sum);
        }
        return counts;
    }
}
