package com.deepskilling.library;
public class LibrarySearch {
    public static Book linearByTitle(Book[] books, String title) {
        for (Book b : books) if (b.getTitle().equalsIgnoreCase(title)) return b;
        return null;
    }
    public static Book binaryByTitle(Book[] sortedBooks, String title) {
        int lo = 0, hi = sortedBooks.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = sortedBooks[mid].getTitle().compareToIgnoreCase(title);
            if (cmp == 0) return sortedBooks[mid];
            if (cmp < 0) lo = mid + 1; else hi = mid - 1;
        }
        return null;
    }
}
