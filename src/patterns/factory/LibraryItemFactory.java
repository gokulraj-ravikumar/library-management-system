package patterns.factory;

import entity.Book;
import entity.LibraryItem;

public class LibraryItemFactory {
    public static LibraryItem createItem(String type, String title, String author, String id, int year) {
        if ("BOOK".equalsIgnoreCase(type)) {
            return new Book(title, author, id, year);
        }
        throw new IllegalArgumentException("Unknown item type: " + type);
    }
}