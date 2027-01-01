package com.example.AuthorMS.repository;

import com.example.AuthorMS.models.Book;
import com.example.AuthorMS.projections.BookProjections;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookRepository extends JpaRepository<Book,Integer> {

    @Query(value = """
            SELECT b.title as title,
            b.totalPages as totalPages,
            b.isIssued as isIssued,
            b.genre as genre,
            b.price as price
            FROM BOOK b
            """)
    Page<BookProjections> findAllBook(Pageable pageable);
}
