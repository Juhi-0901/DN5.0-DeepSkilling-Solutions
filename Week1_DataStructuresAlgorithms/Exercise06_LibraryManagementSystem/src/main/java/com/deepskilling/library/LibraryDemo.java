package com.deepskilling.library;
import java.util.Arrays;
public class LibraryDemo {
    public static void main(String[] args) {
        Book[] books = {
                new Book(3, "Clean Code", "Robert Martin"),
                new Book(1, "Effective Java", "Joshua Bloch"),
                new Book(2, "The Pragmatic Programmer", "Hunt & Thomas"),
                new Book(4, "Head First Design Patterns", "Freeman"),
        };
        System.out.println("Linear 'Clean Code' -> " + LibrarySearch.linearByTitle(books, "Clean Code"));
        Book[] sorted = books.clone();
        Arrays.sort(sorted);
        System.out.println("Binary 'Effective Java' -> " + LibrarySearch.binaryByTitle(sorted, "Effective Java"));
        System.out.println("Binary 'Missing Book' -> " + LibrarySearch.binaryByTitle(sorted, "Missing Book"));
    }
}
