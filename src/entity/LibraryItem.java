package entity;

public interface LibraryItem {
    String getId();
    String getTitle();
    String getAuthor();
    boolean isAvailable();
    void setAvailable(boolean available);
}