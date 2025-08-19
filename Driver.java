import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

public class Driver {
    private static List<Book> books;
    
    public static void main(String[] args) {
        // Read the dataset
        books = DatasetReader.readDataset("bestsellers_with_categories.csv");
        
        if (books.isEmpty()) {
            System.out.println("No books found or error reading dataset.");
            return;
        }
        
        System.out.println("Dataset loaded successfully! Total books: " + books.size());
        System.out.println("=".repeat(60));
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            displayMenu();
            System.out.print("Enter your choice (1-6): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter author name: ");
                    String authorName = scanner.nextLine();
                    totalBooksByAuthor(authorName);
                    break;
                case 2:
                    allAuthorsInDataset();
                    break;
                case 3:
                    System.out.print("Enter author name: ");
                    String author = scanner.nextLine();
                    allBooksByAuthor(author);
                    break;
                case 4:
                    System.out.print("Enter user rating: ");
                    double rating = scanner.nextDouble();
                    classifyByUserRating(rating);
                    break;
                case 5:
                    System.out.print("Enter author name: ");
                    scanner.nextLine(); // Consume newline
                    String authorForPrice = scanner.nextLine();
                    priceOfAllBooksByAuthor(authorForPrice);
                    break;
                case 6:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
            System.out.println("\n" + "=".repeat(60));
        }
    }
    
    private static void displayMenu() {
        System.out.println("Amazon Bestselling Books Analysis");
        System.out.println("1. Total number of books by an author");
        System.out.println("2. All authors in the dataset");
        System.out.println("3. Names of all books by an author");
        System.out.println("4. Classify books by user rating");
        System.out.println("5. Price of all books by an author");
        System.out.println("6. Exit");
        System.out.println("-".repeat(40));
    }
    
    // Task 1: Total number of books by an author
    public static void totalBooksByAuthor(String authorName) {
        int count = 0;
        
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName.trim())) {
                count++;
            }
        }
        
        System.out.println("Total number of books by '" + authorName + "': " + count);
    }
    
    // Task 2: All authors in the dataset
    public static void allAuthorsInDataset() {
        Set<String> uniqueAuthors = new HashSet<>();
        
        for (Book book : books) {
            uniqueAuthors.add(book.getAuthor());
        }
        
        System.out.println("All authors in the dataset (" + uniqueAuthors.size() + " unique authors):");
        System.out.println("-".repeat(50));
        
        List<String> sortedAuthors = new ArrayList<>(uniqueAuthors);
        sortedAuthors.sort(String.CASE_INSENSITIVE_ORDER);
        
        for (String author : sortedAuthors) {
            System.out.println("• " + author);
        }
    }
    
    // Task 3: Names of all books by an author
    public static void allBooksByAuthor(String authorName) {
        List<String> bookTitles = new ArrayList<>();
        
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName.trim())) {
                bookTitles.add(book.getTitle());
            }
        }
        
        if (bookTitles.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
        } else {
            System.out.println("Books by '" + authorName + "' (" + bookTitles.size() + " books):");
            System.out.println("-".repeat(50));
            
            for (String title : bookTitles) {
                System.out.println("• " + title);
            }
        }
    }
    
    // Task 4: Classify books by user rating
    public static void classifyByUserRating(double rating) {
        List<Book> matchingBooks = new ArrayList<>();
        
        for (Book book : books) {
            if (Math.abs(book.getUserRating() - rating) < 0.01) { 
                matchingBooks.add(book);
            }
        }
        
        if (matchingBooks.isEmpty()) {
            System.out.println("No books found with rating: " + rating);
        } else {
            System.out.println("Books with rating " + rating + " (" + matchingBooks.size() + " books):");
            System.out.println("-".repeat(50));
            
            for (Book book : matchingBooks) {
                System.out.println("• " + book.getTitle() + " by " + book.getAuthor() + 
                                 " (Price: $" + book.getPrice() + ", Year: " + book.getYear() + ")");
            }
        }
    }
    
    
    public static void priceOfAllBooksByAuthor(String authorName) {
        List<Book> authorBooks = new ArrayList<>();
        
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName.trim())) {
                authorBooks.add(book);
            }
        }
        
        if (authorBooks.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
        } else {
            System.out.println("Books and prices by '" + authorName + "':");
            System.out.println("-".repeat(50));
            
            double totalPrice = 0;
            for (Book book : authorBooks) {
                System.out.println("• " + book.getTitle() + " - $" + book.getPrice());
                totalPrice += book.getPrice();
            }
            
            System.out.println("-".repeat(50));
            System.out.println("Total books: " + authorBooks.size());
            System.out.printf("Total price: $%.2f%n", totalPrice);
            System.out.printf("Average price: $%.2f%n", totalPrice / authorBooks.size());
        }
    }
}