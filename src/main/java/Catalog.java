import java.util.ArrayList;
import java.util.List;

public final class Catalog {
    private final List<Book> books = new ArrayList<>();

    public Catalog() {
        add("Фантастика", "Лем", "Солярис", "1961");
        add("Проза", "Булгаков", "Мастер и Маргарита", "1967");
        add("Фантастика", "Стругацкие", "Пикник на обочине", "1972");
        add("Детектив", "Кристи", "Убийство в Восточном экспрессе", "1934");
        add("Проза", "Толстой", "Анна Каренина", "1877");
        add("Детектив", "Конан Дойл", "Собака Баскервилей", "1902");
        add("Фантастика", "Брэдбери", "451 градус по Фаренгейту", "1953");
        add("Детектив", "Кристи", "Загадка Эндхауза", "1934");
    }

    public List<Book> getBooks() {
        return List.copyOf(books);
    }

    public int size() {
        return books.size();
    }

    public Book get(int index) {
        if (index < 0 || index >= books.size()) {
            throw new IllegalArgumentException("Ничего не выбрано");
        }
        return books.get(index);
    }

    public void add(String genre, String author, String title, String year) {
        books.add(readBook(genre, author, title, year, false));
    }

    public void update(int index, String genre, String author, String title, String year) {
        Book selected = get(index);
        books.set(index, readBook(genre, author, title, year, selected.isIssued()));
    }

    public void remove(int index) {
        get(index);
        books.remove(index);
    }

    public void setIssued(int index, boolean issued) {
        books.set(index, get(index).withIssued(issued));
    }

    private Book readBook(String genre, String author, String title, String year, boolean issued) {
        if (genre.isBlank() || author.isBlank() || title.isBlank() || year.isBlank()) {
            throw new IllegalArgumentException("Поля не заполнены");
        }

        int publicationYear;
        try {
            publicationYear = Integer.parseInt(year.strip());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Год должен быть числом");
        }
        return new Book(genre.strip(), author.strip(), title.strip(), publicationYear, issued);
    }
}
