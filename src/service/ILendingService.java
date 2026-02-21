package service;

public interface ILendingService {
    boolean checkoutItem(String itemId, String patronId);
    boolean returnItem(String itemId);
}
