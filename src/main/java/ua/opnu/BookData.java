package ua.opnu;

public class BookData implements Comparable<BookData> {

    private String title;
    private String author;
    private int reviews;
    private double total;

    public BookData(String title, String author, int reviews, double total) {
        this.title = title;
        this.author = author;
        this.reviews = reviews;
        this.total = total;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getReviews() {
        return reviews;
    }

    public double getTotal() {
        return total;
    }

    // Рейтинг = загальна сума оцінок / кількість оцінок (якщо оцінок немає - 0)
    public double getRating() {
        return reviews == 0 ? 0 : total / reviews;
    }

    /*
     * Книга з вищим рейтингом вважається "меншою", тобто при сортуванні
     * стоїть першою. При однаковому рейтингу - порівняння за назвою.
     */
    @Override
    public int compareTo(BookData other) {
        int result = Double.compare(other.getRating(), this.getRating());
        if (result != 0) {
            return result;
        }
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return String.format("\"%s\" (%s), рейтинг %.2f", title, author, getRating());
    }
}
