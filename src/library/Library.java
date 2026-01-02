package library;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private String name;
    private final List<Book> books = new ArrayList<>();
    private final List<LibraryMember> members = new ArrayList<>();

    public Library(String name) {
        this.name = name;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added book: " + book.getTitle());
    }

    public void addMember(LibraryMember member) {
        members.add(member);
        System.out.println("Added member: " + member.getName());
    }

    public List<Book> getBooks() { return books; }
    public List<LibraryMember> getMembers() { return members; }

    @Override
    public String toString() {
        return "Library{name='" + name + "', books=" + books.size() + ", members=" + members.size() + "}";
    }
}