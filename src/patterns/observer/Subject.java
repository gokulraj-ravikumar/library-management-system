package patterns.observer;

import entity.LibraryItem;

public interface Subject {
    void addReservation(String itemId, Observer patron);
    void removeReservation(String itemId, Observer patron);
    void notifyWaitlist(LibraryItem item);
}