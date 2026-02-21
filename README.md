# Advanced Library Management System

A robust Java application demonstrating advanced Object-Oriented Design, SOLID principles, and proven design patterns.

## Architecture & Principles

This system was built with a strong emphasis on scalable design:

* **Single Responsibility Principle (SRP):** Core entities (like `Book`) are strictly data containers. Business logic is delegated to dedicated services (`InventoryService`, `LendingService`).
* **Open/Closed Principle (OCP):** The system relies on the `LibraryItem` interface. New item types (Magazines, DVDs) can be added via the Factory without altering the core search or lending logic.
* **Dependency Inversion (DIP):** Higher-level modules depend on abstractions (interfaces like `IInventoryService` and `ILendingService`) rather than concrete implementations.

### Implemented Patterns

1.  **Factory Pattern:** Centralizes the instantiation of library items, making it easy to support various media types in the future.
2.  **Observer Pattern:** Powers the `ReservationService`. Patrons can subscribe to an item and are automatically notified when the state of that item changes to "returned."
3.  **Strategy Pattern:** Used for generating reading suggestions. Recommendation algorithms (e.g., Author-based vs. Genre-based) can be swapped dynamically at runtime.

## Class Diagram

```mermaid
classDiagram
    class LibraryItem {
        <<interface>>
        +getId() String
        +getTitle() String
        +getAuthor() String
        +isAvailable() boolean
        +setAvailable(boolean)
    }

    class Book {
        -String title
        -String author
        -String isbn
        -int publicationYear
        -boolean available
    }

    class Transaction {
        -String transactionId
        -LibraryItem item
        -String patronId
        -LocalDate checkoutDate
        -LocalDate returnDate
        +markReturned()
    }

    class Observer {
        <<interface>>
        +update(LibraryItem item)
    }

    class Subject {
        <<interface>>
        +addReservation(String itemId, Observer patron)
        +removeReservation(String itemId, Observer patron)
        +notifyWaitlist(LibraryItem item)
    }

    class Patron {
        -String id
        -String name
        -List~Transaction~ borrowingHistory
        +addTransaction(Transaction)
        +update(LibraryItem)
    }

    class LibraryItemFactory {
        +createItem(String type, String title, String author, String id, int year)$ LibraryItem
    }

    class RecommendationStrategy {
        <<interface>>
        +recommend(Patron, List~LibraryItem~) List~LibraryItem~
    }

    class AuthorBasedRecommendation {
        +recommend(Patron, List~LibraryItem~) List~LibraryItem~
    }

    class IInventoryService {
        <<interface>>
        +addItem(LibraryItem)
        +removeItem(String)
        +getItem(String) LibraryItem
        +getAllAvailableItems() List~LibraryItem~
    }

    class InventoryService {
        -Map~String, LibraryItem~ inventory
    }

    class ILendingService {
        <<interface>>
        +checkoutItem(String, String) boolean
        +returnItem(String) boolean
    }

    class LendingService {
        -IInventoryService inventoryService
        -ReservationService reservationService
    }

    class ReservationService {
        -Map~String, List~Observer~~ waitlists
    }
    
    class SearchEngine {
        -IInventoryService inventoryService
        +searchByTitle(String) List~LibraryItem~
    }

    class Branch {
        -String branchName
        -IInventoryService inventoryService
        +transferItemTo(Branch, String)
    }

    %% Relationships
    LibraryItem <|.. Book : implements
    Observer <|.. Patron : implements
    Subject <|.. ReservationService : implements
    RecommendationStrategy <|.. AuthorBasedRecommendation : implements
    IInventoryService <|.. InventoryService : implements
    ILendingService <|.. LendingService : implements

    LendingService --> IInventoryService : uses
    LendingService --> ReservationService : uses
    ReservationService --> Observer : notifies
    Patron --> Transaction : tracks
    Transaction --> LibraryItem : references
    LibraryItemFactory ..> LibraryItem : creates
    Branch o-- IInventoryService : owns
    SearchEngine --> IInventoryService : queries

```
