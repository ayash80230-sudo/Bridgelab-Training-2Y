
import java.util.Scanner;

class Book {
    int bookId;
    String title;
    String author;
    double price;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

class BookNode {
    Book data;
    BookNode next;

    BookNode(Book data) {
        this.data = data;
        next = null;
    }
}

class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    HistoryNode(Book data) {
        this.data = data;
        prev = null;
        next = null;
    }

    class ReadingHistory {
        HistoryNode head;
        HistoryNode tail;

        public void addHistory(Book book) {
            HistoryNode node = new HistoryNode(book);

            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                node.prev = tail;
                tail = node;
            }
        }

        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current.prev != null)
                        current.prev.next = current.next;
                    else
                        head = current.next;

                    if (current.next != null)
                        current.next.prev = current.prev;
                    else
                        tail = current.prev;

                    return true;
                }

                current = current.next;
            }

            return false;
        }

        public void displayForward() {
            HistoryNode current = head;

            System.out.print("Forward History: ");

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.data);

                if (current.next != null)
                    System.out.print(" <-> ");

                current = current.next;
            }

            System.out.println();
        }

        public void displayBackward() {
            HistoryNode current = tail;

            System.out.print("Backward History: ");

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.data);

                if (current.prev != null)
                    System.out.print(" <-> ");

                current = current.prev;
            }

            System.out.println();
        }
    }
}

class Library {
    BookNode head;

    public void addBook(Book book) {
        BookNode node = new BookNode(book);

        if (head == null || head.data.bookId >= book.bookId) {
            node.next = head;
            head = node;
            return;
        }

        BookNode current = head;

        while (current.next != null &&
               current.next.data.bookId < book.bookId) {
            current = current.next;
        }

        node.next = current.next;
        current.next = node;
    }

    public BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    public int searchByTitleRecursive(BookNode head, String query) {
        if (head == null)
            return 0;

        int count = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    public void displayCatalog() {
        if (head == null) {
            System.out.println("Library is empty.");
            return;
        }

        System.out.println("\nUnique Book Catalog:");

        BookNode current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public Book findBook(int bookId) {
        BookNode current = head;

        while (current != null) {
            if (current.data.bookId == bookId)
                return current.data;

            current = current.next;
        }

        return null;
    }

    class ReservationQueue {
        class QueueNode {
            String name;
            QueueNode next;

            QueueNode(String name) {
                this.name = name;
                next = null;
            }
        }

        QueueNode front;
        QueueNode rear;

        public void joinWaitlist(String studentName) {
            QueueNode node = new QueueNode(studentName);

            if (rear == null) {
                front = rear = node;
            } else {
                rear.next = node;
                rear = node;
            }

            System.out.println("Student added to waitlist.");
        }

        public String allocateBook() {
            if (front == null)
                return null;

            String name = front.name;
            front = front.next;

            if (front == null)
                rear = null;

            return name;
        }

        public void displayWaitlist() {
            QueueNode current = front;

            System.out.print("Waitlist: ");

            if (current == null) {
                System.out.println("Empty");
                return;
            }

            while (current != null) {
                System.out.print(current.name);

                if (current.next != null)
                    System.out.print(" -> ");

                current = current.next;
            }

            System.out.println();
        }
    }
}

class BookIssue {
    class IssueNode {
        String studentName;
        Book book;
        IssueNode next;

        IssueNode(String studentName, Book book) {
            this.studentName = studentName;
            this.book = book;
            next = null;
        }
    }

    IssueNode head;

    public boolean isIssued(int bookId) {
        IssueNode current = head;

        while (current != null) {
            if (current.book.bookId == bookId)
                return true;

            current = current.next;
        }

        return false;
    }

    public boolean issueBook(String studentName, Book book) {
        if (isIssued(book.bookId)) {
            System.out.println("Book is already issued.");
            return false;
        }

        IssueNode node = new IssueNode(studentName, book);

        if (head == null) {
            head = node;
        } else {
            IssueNode current = head;

            while (current.next != null)
                current = current.next;

            current.next = node;
        }

        System.out.println(book.title + " issued to " + studentName);
        return true;
    }

    public String getStudent(int bookId) {
        IssueNode current = head;

        while (current != null) {
            if (current.book.bookId == bookId)
                return current.studentName;

            current = current.next;
        }

        return null;
    }

    public boolean removeIssue(int bookId) {
        IssueNode current = head;
        IssueNode previous = null;

        while (current != null) {
            if (current.book.bookId == bookId) {
                if (previous == null)
                    head = current.next;
                else
                    previous.next = current.next;

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    public void displayIssuedBooks() {
        IssueNode current = head;

        System.out.println("\nIssued Book Records:");

        if (current == null) {
            System.out.println("No books are currently issued.");
            return;
        }

        while (current != null) {
            System.out.println("Student: " + current.studentName);
            System.out.println("Book: " + current.book);
            System.out.println("------------------------");

            current = current.next;
        }
    }
}

class ReturnStack {
    class StackNode {
        Book data;
        StackNode next;

        StackNode(Book data) {
            this.data = data;
            next = null;
        }
    }

    StackNode top;

    public void returnBook(Book book) {
        StackNode node = new StackNode(book);
        node.next = top;
        top = node;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book book = top.data;
        top = top.next;

        return book;
    }

    public Book peekTopReturn() {
        if (top == null)
            return null;

        return top.data;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();
        BookIssue issue = new BookIssue();
        ReturnStack stack = new ReturnStack();

        HistoryNode historyNode = new HistoryNode(null);
        HistoryNode.ReadingHistory history =
                historyNode.new ReadingHistory();

        Library.ReservationQueue queue =
                library.new ReservationQueue();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" SMART LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book to Student");
            System.out.println("5. Manage Reading History");
            System.out.println("6. Return Book");
            System.out.println("7. Reservation Waitlist");
            System.out.println("8. Display Issued Books");
            System.out.println("9. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (library.findBook(id) != null) {
                        System.out.println("Book ID already exists.");
                        break;
                    }

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    library.addBook(new Book(id, title, author, price));
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    library.head = library.removeDuplicates(library.head);
                    library.displayCatalog();
                    break;

                case 3:
                    System.out.print("Enter title or keyword: ");
                    String query = sc.nextLine();

                    System.out.println("\nSearch Results:");

                    int matches = library.searchByTitleRecursive(
                            library.head, query);

                    System.out.println("Total Matches: " + matches);
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String student = sc.nextLine();

                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();
                    sc.nextLine();

                    Book issueBook = library.findBook(issueId);

                    if (issueBook == null) {
                        System.out.println("Book not found.");
                    } else {
                        issue.issueBook(student, issueBook);
                    }
                    break;

                case 5:
                    int historyChoice;

                    do {
                        System.out.println("\n--- READING HISTORY ---");
                        System.out.println("1. Add History");
                        System.out.println("2. Remove History");
                        System.out.println("3. Display Forward");
                        System.out.println("4. Display Backward");
                        System.out.println("5. Back to Main Menu");

                        System.out.print("Enter choice: ");
                        historyChoice = sc.nextInt();

                        switch (historyChoice) {

                            case 1:
                                System.out.print("Enter Book ID: ");
                                int historyId = sc.nextInt();

                                Book historyBook =
                                        library.findBook(historyId);

                                if (historyBook != null) {
                                    history.addHistory(historyBook);
                                    System.out.println("History added.");
                                } else {
                                    System.out.println("Book not found.");
                                }
                                break;

                            case 2:
                                System.out.print("Enter Book ID: ");
                                int removeId = sc.nextInt();

                                if (history.removeHistory(removeId))
                                    System.out.println("History removed.");
                                else
                                    System.out.println("Book not found in history.");
                                break;

                            case 3:
                                history.displayForward();
                                break;

                            case 4:
                                history.displayBackward();
                                break;

                            case 5:
                                System.out.println("Returning to main menu.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }

                    } while (historyChoice != 5);

                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();

                    Book returnBook = library.findBook(returnId);

                    if (returnBook == null) {
                        System.out.println("Book not found.");
                    } else if (!issue.isIssued(returnId)) {
                        System.out.println("This book is not currently issued.");
                    } else {
                        String borrower = issue.getStudent(returnId);

                        stack.returnBook(returnBook);

                        System.out.println("Book returned by: " + borrower);
                        System.out.println("Top of Drop-Box: " +
                                stack.peekTopReturn());

                        Book processed = stack.processReturn();

                        if (processed != null) {
                            issue.removeIssue(returnId);
                            System.out.println("Processed Return: " + processed);
                            System.out.println("Book successfully reshelved.");
                        }
                    }
                    break;

                case 7:
                    int queueChoice;

                    do {
                        System.out.println("\n--- RESERVATION WAITLIST ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. Allocate Book");
                        System.out.println("3. Display Waitlist");
                        System.out.println("4. Back to Main Menu");

                        System.out.print("Enter choice: ");
                        queueChoice = sc.nextInt();
                        sc.nextLine();

                        switch (queueChoice) {

                            case 1:
                                System.out.print("Enter Student Name: ");
                                String name = sc.nextLine();

                                queue.joinWaitlist(name);
                                break;

                            case 2:
                                String allocated = queue.allocateBook();

                                if (allocated == null)
                                    System.out.println("Waitlist is empty.");
                                else
                                    System.out.println("Allocated to: " + allocated);
                                break;

                            case 3:
                                queue.displayWaitlist();
                                break;

                            case 4:
                                System.out.println("Returning to main menu.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }

                    } while (queueChoice != 4);

                    break;

                case 8:
                    issue.displayIssuedBooks();
                    break;

                case 9:
                    System.out.println("Thank you for using Smart Library Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}