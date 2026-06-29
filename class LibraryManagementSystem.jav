import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\n------ Book List ------");
                        for (Book b : books) {
                            System.out.println("ID      : " + b.id);
                            System.out.println("Title   : " + b.title);
                            System.out.println("Author  : " + b.author);
                            System.out.println("Status  : " + (b.available ? "Available" : "Borrowed"));
                            System.out.println("----------------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Search: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (Book b : books) {
                        if (b.id == id) {
                            System.out.println("Book Found!");
                            System.out.println("Title  : " + b.title);
                            System.out.println("Author : " + b.author);
                            System.out.println("Status : " + (b.available ? "Available" : "Borrowed"));
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Book not found.");
                    break;

                case 4:
                    System.out.print("Enter Book ID to Borrow: ");
                    id = sc.nextInt();

                    found = false;

                    for (Book b : books) {
                        if (b.id == id) {
                            found = true;
                            if (b.available) {
                                b.available = false;
                                System.out.println("Book borrowed successfully.");
                            } else {
                                System.out.println("Book is already borrowed.");
                            }
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Book not found.");
                    break;

                case 5:
                    System.out.print("Enter Book ID to Return: ");
                    id = sc.nextInt();

                    found = false;

                    for (Book b : books) {
                        if (b.id == id) {
                            found = true;
                            if (!b.available) {
                                b.available = true;
                                System.out.println("Book returned successfully.");
                            } else {
                                System.out.println("Book is already available.");
                            }
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Book not found.");
                    break;

                case 6:
                    System.out.println("Thank you for using Library Management System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}