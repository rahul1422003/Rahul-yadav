import in.com.Book;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     library L1 = new library();
     while(true)
     {
         System.out.println(" Library managment system");
         System.out.println("1.Add new Book");
         System.out.println("2. view All Books");
         System.out.println("3.Exit");
         System.out.println("Enter your choice");

         int choice= sc.nextInt();

         switch (choice)
         {
             case 1:
                 System.out.println("Enter Book title");
                 String title = sc.next();
                 System.out.println("Enter author name");
                 String author= sc.nextLine();
                 System.out.println("Enter Book edition");
                 String edition= sc.nextLine();
                 System.out.println("Enter published year");
                 int year= sc.nextInt();

                 Book newBook = new Book(title, author, edition, year);
                 library.addBook(newBook);
                 break;

             case 2:
                 System.out.println("List of Book:");
                 library.viewAllBooks();
                 break;

             case 3:
                 System.out.println("Exit");
                 break;
             default:
                 System.out.println("Invalid choice");
         }
     }
    }
}
