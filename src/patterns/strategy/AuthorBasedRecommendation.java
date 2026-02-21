package patterns.strategy;

import entity.LibraryItem;
import entity.Patron;
import java.util.List;
import java.util.stream.Collectors;

public class AuthorBasedRecommendation implements RecommendationStrategy {
    @Override
    public List<LibraryItem> recommend(Patron patron, List<LibraryItem> availableItems) {
        if (patron.getBorrowingHistory().isEmpty()) return List.of();

        String lastAuthor = patron.getBorrowingHistory().get(patron.getBorrowingHistory().size() - 1)
                .getItem().getAuthor();

        return availableItems.stream()
                .filter(item -> item.getAuthor().equals(lastAuthor) && item.isAvailable())
                .collect(Collectors.toList());
    }
}