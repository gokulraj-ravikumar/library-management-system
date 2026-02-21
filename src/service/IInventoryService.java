package service;

import entity.LibraryItem;
import java.util.List;

public interface IInventoryService {
    void addItem(LibraryItem item);
    void removeItem(String itemId);
    LibraryItem getItem(String itemId);
    List<LibraryItem> getAllAvailableItems();
}
