package service;

import entity.LibraryItem;
import service.IInventoryService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.logging.Logger;

public class InventoryService implements IInventoryService {
    private static final Logger logger = Logger.getLogger(InventoryService.class.getName());
    private Map<String, LibraryItem> inventory = new HashMap<>();

    @Override
    public void addItem(LibraryItem item) {
        inventory.put(item.getId(), item);
        logger.info("Added item to inventory: " + item.getTitle());
    }

    @Override
    public void removeItem(String itemId) {
        inventory.remove(itemId);
    }

    @Override
    public LibraryItem getItem(String itemId) {
        return inventory.get(itemId);
    }

    @Override
    public List<LibraryItem> getAllAvailableItems() {
        return inventory.values().stream()
                .filter(LibraryItem::isAvailable)
                .collect(Collectors.toList());
    }
}