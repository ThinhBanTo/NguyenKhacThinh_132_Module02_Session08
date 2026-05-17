package Session08.b2;

public class Book {
    //
    private String title;
    private String author;
    private double price;
    //

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    //
    public String getTitle(String javaBackend) {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor(String nguyễnDuyQuang) {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice(int i) {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    //
    public void printInfo() {
        System.out.println("Thông tin của quyển sách:");
        System.out.println("Title: " + this.title+", Author: " + this.author+", Price: " + this.price);
    }
}
