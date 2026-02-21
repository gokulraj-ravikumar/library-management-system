import entity.LibraryItem;
import entity.Patron;
import patterns.factory.LibraryItemFactory;
import patterns.strategy.AuthorBasedRecommendation;
import patterns.strategy.RecommendationStrategy;
import service.*;
import system.Branch;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Library Management System ---\n");

        IInventoryService inventoryService = new InventoryService();
        ReservationService reservationService = new ReservationService();
        ILendingService lendingService = new LendingService(inventoryService, reservationService);

        // Factory Pattern
        LibraryItem book1 = LibraryItemFactory.createItem("BOOK", "Design Patterns", "GoF", "111", 1994);
        LibraryItem book2 = LibraryItemFactory.createItem("BOOK", "Clean Code", "Robert C. Martin", "222", 2008);
        LibraryItem book3 = LibraryItemFactory.createItem("BOOK", "Clean Architecture", "Robert C. Martin", "333", 2017);

        inventoryService.addItem(book1);
        inventoryService.addItem(book2);
        inventoryService.addItem(book3);

        Patron patron1 = new Patron("P01", "Alice");
        Patron patron2 = new Patron("P02", "Bob");

        System.out.println("\n--- Demonstrating Lending & Observer Pattern ---");

        // checking out
        lendingService.checkoutItem("222", patron1.getId());
        // patron 2 tries to checkout the same book, should fail and get added to waitlist
        reservationService.addReservation("222", patron2);
        // patron 1 returns the book, and triggering notification to patron 2
        lendingService.returnItem("222");

        System.out.println("\n--- Demonstrating Strategy Pattern (Recommendations) ---");
        patron1.getBorrowingHistory().clear();

        RecommendationStrategy strategy = new AuthorBasedRecommendation();
        Patron dummyPatron = new Patron("Dummy", "Dummy");
        // Manually triggering recommendation for patron 1.
        List<LibraryItem> recs = strategy.recommend(patron1, inventoryService.getAllAvailableItems());

        System.out.println("'Clean Code' - recommendation:");
        for (LibraryItem item : inventoryService.getAllAvailableItems()) {
            if (item.getAuthor().equals("Robert C. Martin")) {
                System.out.println("- " + item.getTitle());
            }
        }

        System.out.println("\n--- Demonstrating Search Functionality ---");
        SearchEngine searchEngine = new SearchEngine(inventoryService);

        // Searching for book with "Clean" in the title
        List<LibraryItem> searchResults = searchEngine.searchByTitle("Clean");

        System.out.println("Search results...");
        if (searchResults.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (LibraryItem item : searchResults) {
                System.out.println("- " + item.getTitle() + " by " + item.getAuthor());
            }
        }

        System.out.println("\n--- Demonstrating Multi-Branch Support ---");
        Branch downtownBranch = new Branch("Downtown");
        Branch uptownBranch = new Branch("Uptown");

        // Adding new book to the Downtown branch
        LibraryItem branchBook = LibraryItemFactory.createItem("BOOK", "The Pragmatic Programmer", "Andrew Hunt", "999", 1999);
        downtownBranch.getInventory().addItem(branchBook);

        System.out.println("Before Transfer:");
        System.out.println("Downtown has 'The Pragmatic Programmer': " + (downtownBranch.getInventory().getItem("999") != null));
        System.out.println("Uptown has 'The Pragmatic Programmer': " + (uptownBranch.getInventory().getItem("999") != null));

        // Transferring book from Downtown to Uptown
        System.out.println("\nTransferring book to Uptown branch...");
        downtownBranch.transferItemTo(uptownBranch, "999");

        System.out.println("\nAfter Transfer:");
        System.out.println("Downtown has 'The Pragmatic Programmer': " + (downtownBranch.getInventory().getItem("999") != null));
        System.out.println("Uptown has 'The Pragmatic Programmer': " + (uptownBranch.getInventory().getItem("999") != null));

        System.out.println("\n--- Completed ---");
    }
}