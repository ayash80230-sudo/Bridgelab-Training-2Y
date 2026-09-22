import java.util.Scanner;

public class LibraryManagementSystem {

    // Book class
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public void display() {
            System.out.println("[" + bookId + "] " + title
                    + " - " + author + " - Rs. " + price);
        }
    }

    // Task 1: Remove duplicate books in-place
    public static int removeDuplicates(Book[] books, int n) {

        if (n == 0) {
            return 0;
        }

        int uniqueCount = 1;

        for (int i = 1; i < n; i++) {

            // Since array is sorted by bookId
            if (books[i].bookId != books[uniqueCount - 1].bookId) {

                books[uniqueCount] = books[i];
                uniqueCount++;
            }
        }

        return uniqueCount;
    }

    // Task 2: Search books by partial title
    public static void searchByTitle(Book[] books, int count, String query) {

        boolean found = false;

        query = query.toLowerCase();

        System.out.println("\nSearch Results for '" + query + "':");

        for (int i = 0; i < count; i++) {

            if (books[i].title.toLowerCase().contains(query)) {

                System.out.println("- Found: [" + books[i].bookId + "] "
                        + books[i].title
                        + " (Rs. " + books[i].price + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found.");
        }
    }

    // Task 3: Selection Sort by price
    public static void sortByPrice(Book[] books, int count) {

        int swaps = 0;

        for (int i = 0; i < count - 1; i++) {

            int minIndex = i;

            // Find minimum price
            for (int j = i + 1; j < count; j++) {

                if (books[j].price < books[minIndex].price) {
                    minIndex = j;
                }
            }

            // Swap
            if (minIndex != i) {

                Book temp = books[i];
                books[i] = books[minIndex];
                books[minIndex] = temp;

                swaps++;
            }
        }

        System.out.println("\nTotal Swaps: " + swaps);
    }

    // Task 4: Binary Search by price
    public static int searchByPrice(Book[] books, int count,
                                    double targetPrice) {

        int left = 0;
        int right = count - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (books[mid].price == targetPrice) {
                return mid;
            }

            if (books[mid].price < targetPrice) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    // Task 5: Sliding Window
    public static int minBooksForTargetCost(Book[] books,
                                            int count,
                                            double targetCost) {

        int left = 0;
        double currentSum = 0;

        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < count; right++) {

            // Add current book to window
            currentSum += books[right].price;

            // Shrink window while sum is enough
            while (currentSum >= targetCost) {

                int currentLength = right - left + 1;

                if (currentLength < minLength) {
                    minLength = currentLength;
                }

                currentSum -= books[left].price;
                left++;
            }
        }

        // No valid window found
        if (minLength == Integer.MAX_VALUE) {
            return 0;
        }

        return minLength;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial books
        Book[] books = {
            new Book(101, "Data Structures", "Mark", 400.0),
            new Book(101, "Data Structures", "Mark", 400.0),
            new Book(102, "Java Basics", "James", 300.0),
            new Book(103, "Python Guide", "Guido", 600.0),
            new Book(104, "Database Systems", "Raghu", 500.0),
            new Book(105, "Computer Networks", "Andrew", 700.0)
        };

        int count = books.length;

        // -------------------------------
        // TASK 1
        // -------------------------------

        System.out.println("===== TASK 1: REMOVE DUPLICATES =====");

        count = removeDuplicates(books, count);

        System.out.println("Unique Books Count: " + count);

        for (int i = 0; i < count; i++) {
            books[i].display();
        }

        // -------------------------------
        // TASK 2
        // -------------------------------

        System.out.println("\n===== TASK 2: SEARCH BY TITLE =====");

        System.out.print("Enter search query: ");
        String query = sc.nextLine();

        searchByTitle(books, count, query);

        // -------------------------------
        // TASK 3
        // -------------------------------

        System.out.println("\n===== TASK 3: SORT BY PRICE =====");

        sortByPrice(books, count);

        System.out.println("Books Sorted by Price:");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". [" +
                    books[i].bookId + "] " +
                    books[i].title +
                    " - Rs. " + books[i].price);
        }

        // -------------------------------
        // TASK 4
        // -------------------------------

        System.out.println("\n===== TASK 4: SEARCH BY PRICE =====");

        System.out.print("Enter price to search: ");
        double targetPrice = sc.nextDouble();

        int index = searchByPrice(books, count, targetPrice);

        if (index != -1) {

            System.out.println("Book found at index " + index + ": "
                    + "[" + books[index].bookId + "] "
                    + books[index].title
                    + " (Rs. " + books[index].price + ")");

        } else {

            System.out.println("Book with price Rs. "
                    + targetPrice + " not found.");
        }

        // -------------------------------
        // TASK 5
        // -------------------------------

        System.out.println("\n===== TASK 5: SLIDING WINDOW =====");

        System.out.print("Enter target cost: ");
        double targetCost = sc.nextDouble();

        int result = minBooksForTargetCost(
                books, count, targetCost
        );

        if (result == 0) {

            System.out.println(
                    "No consecutive group of books can reach Rs. "
                    + targetCost
            );

        } else {

            System.out.println(
                    "Minimum Consecutive Books Needed: "
                    + result
            );
        }

        sc.close();
    }
}