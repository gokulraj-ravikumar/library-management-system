package system;

import service.IInventoryService;
import service.InventoryService;

public class Branch {
    private String branchName;
    private IInventoryService inventoryService;

    public Branch(String branchName) {
        this.branchName = branchName;
        this.inventoryService = new InventoryService();
    }

    public IInventoryService getInventory() {
        return inventoryService;
    }

    public void transferItemTo(Branch destinationBranch, String itemId) {
        var item = this.inventoryService.getItem(itemId);
        if (item != null) {
            this.inventoryService.removeItem(itemId);
            destinationBranch.getInventory().addItem(item);
        }
    }
}