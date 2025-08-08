public class Book {
    private String title;
    private String author;
    private int publishYear;
    private double price;

    public Book(String title, String author, int publishYear, double price) {
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.printf("%-30s %-20s %-10d %-10.2f\n", title, author, publishYear, price);
    }
}
