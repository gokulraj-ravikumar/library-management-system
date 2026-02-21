package patterns.observer;

import entity.LibraryItem;

public interface Observer {
    void update(LibraryItem item);
}