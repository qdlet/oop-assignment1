package library;

public class LibraryMember {
    private String name;
    private int memberId;
    private int borrowedBooksCount = 0;

    public LibraryMember(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() { return name; }
    public int getBorrowedBooksCount() { return borrowedBooksCount; }

    public void borrowBook() {
        borrowedBooksCount++;
        System.out.println(name + " borrowed a book. Total: " + borrowedBooksCount);
    }

    @Override
    public String toString() {
        return "LibraryMember{name='" + name + "', id=" + memberId + ", borrowed=" + borrowedBooksCount + "}";
    }
}