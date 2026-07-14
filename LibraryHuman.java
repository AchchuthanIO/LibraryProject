import java.util.Scanner;
import java.util.ArrayList;

public class LibraryHuman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> bookNames = new ArrayList();
        ArrayList<Boolean> isAvailable = new ArrayList<>();
       
        bookNames.add("Advanced Calculus");
        isAvailable.add(true);
        bookNames.add("Basic Physics");
        isAvailable.add(true);

        int choice = 0;
        while(choice != 4){
            System.out.println("Menu");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
            System.out.println("Enter new book name: ");
            bookNames.add("name");
            isAvailable.add(true);
                System.out.println("Book added to the system!");
            } else if(choice == 2) {
                System.out.println("Library Books:");
                for(int i = 0; i < bookNames.size(); i++) {
                    System.out.println(i + ". " + bookNames.get(i) + " - Available: " + isAvailable.get(i));
                }
            } else if(choice == 3) {
                System.out.print("Enter the index number of the book to borrow: ");
                int idx = sc.nextInt();
                if(idx >= 0 && idx < bookNames.size()) {
                    if(isAvailable.get(idx) == true) {
                        isAvailable.set(idx, false);
                        System.out.println("You have successfully borrowed the book.");
                    } else {
                        System.out.println("Sorry, this book is already borrowed.");
                    }
                } else {
                    System.out.println("Wrong index number entered.");
                }
            } else if(choice == 4) {
                System.out.println("Exiting system...");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
            }

        }
    }
}