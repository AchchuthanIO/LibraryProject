import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
    String title;
    boolean isAvailable = true;
    Book(String title) { this.title = title; }
    @Override public String toString() { return title + (isAvailable ? " (Available)" : " (Borrowed)"); }
}

public class LibraryAI {
    private static final List<Book> library = new ArrayList<>(List.of(new Book("Calculus 101"), new Book("Physics Basics")));

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\n1. Add | 2. View | 3. Borrow | 4. Exit\nSelect option: ");
            switch (scanner.nextInt()) {
                case 1 -> {
                    System.out.print("Enter book title: ");
                    scanner.nextLine();
                    library.add(new Book(scanner.nextLine()));
                    System.out.println("Book added successfully.");
                }
                case 2 -> library.forEach(System.out::println);
                case 3 -> {
                    System.out.print("Enter exact book title to borrow: ");
                    scanner.nextLine();
                    String target = scanner.nextLine();
                    library.stream().filter(b -> b.title.equalsIgnoreCase(target) && b.isAvailable)
                           .findFirst().ifPresentOrElse(b -> { b.isAvailable = false; System.out.println("Book borrowed!"); },
                           () -> System.out.println("Book unavailable or not found."));
                }
                case 4 -> { System.out.println("Goodbye!"); System.exit(0); }
                default -> System.out.println("Invalid input.");
            }
        }
    }
}