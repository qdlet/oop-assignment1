import library.Book;
import library.Library;
import library.LibraryMember;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling", "ISBN-001");
        Book b2 = new Book("Clean Code", "Robert Martin", "ISBN-002");
        Book b3 = new Book("Effective Java", "Joshua Bloch", "ISBN-003");

        LibraryMember m1 = new LibraryMember("Alexey", 1001);
        LibraryMember m2 = new LibraryMember("Maria", 1002);

        Library library = new Library("City Library");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addMember(m1);
        library.addMember(m2);

        System.out.println("\n=== Books ===");
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);

        System.out.println("\n=== Members ===");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\n=== Library ===");
        System.out.println(library);

        System.out.println("\n--- Actions ---");
        b1.borrow();
        m1.borrowBook();

        System.out.println("\n--- Using getters ---");
        System.out.println("Author of first book: " + b1.getAuthor());
        System.out.println("Total books: " + library.getBooks().size());
        System.out.println("Member borrowed count: " + m1.getBorrowedBooksCount());
    }
}