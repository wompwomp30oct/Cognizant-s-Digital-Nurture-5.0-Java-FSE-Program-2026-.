package com.cognizant.library_management_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cognizant.library_management_boot.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // JpaRepository already provides save(), findAll(), findById(), deleteById(), etc.
    // No method bodies needed — Spring Data JPA generates the implementation at runtime.
}