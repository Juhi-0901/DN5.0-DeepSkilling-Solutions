package com.library.repository;

import com.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();
    public BookRepository() {
        books.add(new Book(1L, "Effective Java", "Joshua Bloch"));
        books.add(new Book(2L, "Clean Code", "Robert Martin"));
        books.add(new Book(3L, "The Pragmatic Programmer", "Hunt & Thomas"));
    }
    public List<Book> findAll() { return books; }
    public Optional<Book> findById(Long id) { return books.stream().filter(b -> b.getId().equals(id)).findFirst(); }
    public void save(Book book) { books.add(book); }
}
