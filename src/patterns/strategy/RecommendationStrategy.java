package patterns.strategy;

import entity.LibraryItem;
import entity.Patron;

import java.util.List;

public interface RecommendationStrategy {
    List<LibraryItem> recommend(Patron patron, List<LibraryItem> availableItems);
}
