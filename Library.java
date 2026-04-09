import java.util.ArrayList;
import java.util.Scanner;

public class Libary {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<Book>(); 
        Scanner input = new Scanner(System.in);

        int choice = 0;

        while (choice != 5) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Show Available Books");
            System.out.println("5. Exit");

            System.out.println("Enter Choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice ==1) {
                System.out.print(Enter book title: ");
                String title = input.nextln();
                books.add(new Book(title));
                System.out.println("Book added.");
            }

            else if (choice == 2) {
                System.out.print("Enter book title: ");
                String title =input.nextLine();

                boolean found = false;

                for (int i = 0; i< book.size(); i++) {
                    if (book.get(i).getTitle().equalsIgnoreCase(title)) {
                        books.get(i).borrowBook();
                        found = true;
                    }
                }

                else if (choice == 3) { 
                    System.out.print("Enter book title: ");
                    String title = input.nextLine();

                    boolean found = false;

                    for (int i = 0; i < booka.size(); i++ { 
                        if (books.get(i).getTitle().equalsIgnoreCase(title)){
                            books.get(i).returnBook();
                            found = true;
                        }
                    }
                    if (found == false) { 
                        System.out.println("Book not found.");
                       }
            }

            else if (choice == 4) {
                System.out.println("Available books:");

                for (int i = 0; i < books.size(); i++) {
                    if (books.get(i).isBorrowed() == false) {
                        System.out.println(books.get(i).getTitle());
                    }
                }
            }

            else if (choice == 5) {
                System.out.println("Goodbye!");
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}
                        
            

                    
                        
                
            
            
