package entity;

import java.time.LocalDate;

public class Transaction {
    private String transactionId;
    private LibraryItem item;
    private String patronId;
    private LocalDate checkoutDate;
    private LocalDate returnDate;

    public Transaction(String transactionId, LibraryItem item, String patronId) {
        this.transactionId = transactionId;
        this.item = item;
        this.patronId = patronId;
        this.checkoutDate = LocalDate.now();
    }

    public void markReturned() {
        this.returnDate = LocalDate.now();
    }

    public LibraryItem getItem() {
        return item;
    }
}