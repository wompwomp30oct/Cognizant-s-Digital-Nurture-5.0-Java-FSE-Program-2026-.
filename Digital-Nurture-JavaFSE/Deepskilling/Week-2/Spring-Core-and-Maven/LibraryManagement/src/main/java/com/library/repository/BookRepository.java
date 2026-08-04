package com.library.repository;

public class BookRepository {

    public String findBookById(int id) {
        // Simulating a database lookup
        return "Book #" + id + ": The Spring Framework Guide";
    }
}