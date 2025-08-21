import in.com.Book;

import java.util.ArrayList;

public class library {
    private static final ArrayList<Book> books = new ArrayList<>();

    public static void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("All Books in the Library:");
        for (Book b : books) {
            System.out.println(b);
        }

    }

    public static void addBook(Book b) {
   books.add(b);
    }
}
