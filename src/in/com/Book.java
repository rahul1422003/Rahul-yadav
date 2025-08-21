package in.com;

public class Book {
    private String title;
    private String author;
    private String edition;
    private int published_year;


    public Book(String title, String author, String edition, int published_year) {
        this.title = title;
        this.author = author;
        this.edition = edition;
        this.published_year = published_year;
    }

    public String toString() {
        return ("Book name:"+title+"Book author"+author+"Book edition"+edition+"Book published year"+published_year);
    }
}
