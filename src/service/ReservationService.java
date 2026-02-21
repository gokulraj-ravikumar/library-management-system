package service;

import entity.LibraryItem;
import patterns.observer.Observer;
import patterns.observer.Subject;
import java.util.*;

public class ReservationService implements Subject {
    // Maps an Item ID to a list of waiting observers / patrons
    private Map<String, List<Observer>> waitlists = new HashMap<>();

    @Override
    public void addReservation(String itemId, Observer patron) {
        waitlists.computeIfAbsent(itemId, k -> new ArrayList<>()).add(patron);
    }

    @Override
    public void removeReservation(String itemId, Observer patron) {
        List<Observer> waitingList = waitlists.get(itemId);
        if (waitingList != null) {
            waitingList.remove(patron);
        }
    }

    @Override
    public void notifyWaitlist(LibraryItem item) {
        List<Observer> waitingList = waitlists.get(item.getId());
        if (waitingList != null) {
            for (Observer patron : waitingList) {
                patron.update(item);
            }
            // Clear the waitlist for this item after notifying everyone
            waitlists.remove(item.getId());
        }
    }
}