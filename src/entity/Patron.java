package entity;

import patterns.observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Patron implements Observer {
    private String id;
    private String name;
    private List<Transaction> borrowingHistory;

    public Patron(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowingHistory = new ArrayList<>();
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<Transaction> getBorrowingHistory() {
        return borrowingHistory;
    }

    public void addTransaction(Transaction transaction) {
        borrowingHistory.add(transaction);
    }

    @Override
    public void update(LibraryItem item) {
        System.out.println("Notification for " + name + ": '" + item.getTitle() + "' is now available!");
    }
}