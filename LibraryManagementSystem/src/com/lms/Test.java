
package com.lms;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        LibraryService service = new LibraryService();

        while (true) {

            System.out.println("****************************************");
            System.out.println("**** Welcome to Library Management System ****");
            System.out.println("1. Add a New Book   ");
            System.out.println("2. Display All Books   ");
            System.out.println("3. Search Book by ID    ");
            System.out.println("4. Issue a Book          ");
            System.out.println("5. Return a Book      ");
            System.out.println("6. Delete a Book       ");
            System.out.println("7. Exit Application    ");

            System.out.print("Enter your choice: ");

            int choice = obj.nextInt();

            switch (choice) {

            case 1:

                System.out.println("Enter Book ID:");

                int book_id = obj.nextInt();

                obj.nextLine();

                System.out.println("Enter Book Name:");

                String book_name = obj.nextLine();

                System.out.println("Enter Author Name:");

                String author = obj.nextLine();

                service.addBook(book_id, book_name, author);

                break;

            case 2:

                service.displayBooks();

                break;

            case 3:

                System.out.println("Enter Book ID:");

                book_id = obj.nextInt();

                service.searchBook(book_id);

                break;

            case 4:

                System.out.println("Enter Book ID:");

                book_id = obj.nextInt();

                service.issueBook(book_id);

                break;

            case 5:

                System.out.println("Enter Book ID:");

                book_id = obj.nextInt();

                service.returnBook(book_id);

                break;

            case 6:

                System.out.println("Enter Book ID:");

                book_id = obj.nextInt();

                service.deleteBook(book_id);

                break;

            case 7:

                System.out.println("Thank you for using Library Management System");

                obj.close();

                return;

            default:

                System.out.println("Please enter a valid number......");

            }

        }

    }

}
