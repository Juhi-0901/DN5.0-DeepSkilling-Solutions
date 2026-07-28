package com.deepskilling.library;
public class Book implements Comparable<Book> {
    private final int bookId;
    private final String title, author;
    public Book(int bookId, String title, String author) { this.bookId = bookId; this.title = title; this.author = author; }
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    @Override public int compareTo(Book o) { return this.title.compareToIgnoreCase(o.title); }
    @Override public String toString() { return String.format("Book{%d, '%s' by %s}", bookId, title, author); }
}
