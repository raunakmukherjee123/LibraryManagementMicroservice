package com.example.AuthorMS.repository;

import com.example.AuthorMS.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
