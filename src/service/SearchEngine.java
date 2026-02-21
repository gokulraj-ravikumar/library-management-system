package service;

import entity.LibraryItem;
import java.util.List;
import java.util.stream.Collectors;

public class SearchEngine {
    private IInventoryService inventoryService;

    public SearchEngine(IInventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public List<LibraryItem> searchByTitle(String title) {
        return inventoryService.getAllAvailableItems().stream()
                .filter(item -> item.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
}