public final class Book {
    private final String genre;
    private final String author;
    private final String title;
    private final int year;
    private final boolean issued;

    public Book(String genre, String author, String title, int year, boolean issued) {
        this.genre = genre;
        this.author = author;
        this.title = title;
        this.year = year;
        this.issued = issued;
    }

    public String getGenre() {
        return genre;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isIssued() {
        return issued;
    }

    public Book withIssued(boolean issued) {
        return new Book(genre, author, title, year, issued);
    }

    @Override
    public String toString() {
        return (issued ? "[выдана] " : "") + author + " — " + title;
    }
}
