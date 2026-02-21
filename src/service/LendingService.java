package service;

import entity.LibraryItem;
import entity.Patron;
import entity.Transaction;
import service.IInventoryService;
import service.ILendingService;
import java.util.UUID;
import java.util.logging.Logger;

public class LendingService implements ILendingService {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());
    private IInventoryService inventoryService;
    private ReservationService reservationService;

    // Dependency Injection
    public LendingService(IInventoryService inventoryService, ReservationService reservationService) {
        this.inventoryService = inventoryService;
        this.reservationService = reservationService;
    }

    @Override
    public boolean checkoutItem(String itemId, String patronId) {
        LibraryItem item = inventoryService.getItem(itemId);
        if (item != null && item.isAvailable()) {
            item.setAvailable(false);
            logger.info("Checked out: " + item.getTitle() + " to " + patronId);
            return true;
        }
        logger.warning("Checkout failed for item: " + itemId);
        return false;
    }

    @Override
    public boolean returnItem(String itemId) {
        LibraryItem item = inventoryService.getItem(itemId);
        if (item != null && !item.isAvailable()) {
            item.setAvailable(true);
            logger.info("Returned: " + item.getTitle());
            reservationService.notifyWaitlist(item);
            return true;
        }
        return false;
    }
}