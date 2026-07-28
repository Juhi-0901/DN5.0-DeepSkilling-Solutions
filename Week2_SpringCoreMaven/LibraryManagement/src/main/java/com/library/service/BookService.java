package com.library.service;

import com.library.model.Book;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) { this.bookRepository = bookRepository; }
    public BookService() {}
    public void setBookRepository(BookRepository bookRepository) { this.bookRepository = bookRepository; }

    public List<Book> listBooks() { return bookRepository.findAll(); }
    public Book findById(Long id) { return bookRepository.findById(id).orElse(null); }
    public void addBook(Book book) { bookRepository.save(book); }
}
