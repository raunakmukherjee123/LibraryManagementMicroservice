package com.example.AuthorMS.service.service_impl;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.exception_handling.AuthorNotFoundException;
import com.example.AuthorMS.exception_handling.BookNotFoundException;
import com.example.AuthorMS.models.Author;
import com.example.AuthorMS.models.Book;
import com.example.AuthorMS.repository.AuthorRepository;
import com.example.AuthorMS.repository.BookRepository;
import com.example.AuthorMS.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BookResponse add(BookRequest bookRequest) {
        Book book=new Book();

        book.setGenre(bookRequest.getGenre());
        book.setTitle(bookRequest.getTitle());
        book.setPrice(bookRequest.getPrice());
        book.setIsIssued(bookRequest.getIsIssued());
        book.setTotal_pages(bookRequest.getTotal_pages());

        Author author=authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(()->new AuthorNotFoundException("No author found"));

        book.setAuthor(author);

        Book savedBook=bookRepository.save(book);

        return BookResponse.builder()
                .genre(savedBook.getGenre())
                .price(savedBook.getPrice())
                .title(savedBook.getTitle())
                .total_pages(savedBook.getTotal_pages())
                .authorId(savedBook.getAuthor().getId())
                .isIssued(savedBook.getIsIssued())
                .build();
    }

    @Override
    public BookResponse getBookById(Integer id) {
        Book book=bookRepository.findById(id)
                .orElseThrow(()->new BookNotFoundException("No book found of this id"));

        return BookResponse.builder()
                .isIssued(book.getIsIssued())
                .genre(book.getGenre())
                .price(book.getPrice())
                .authorId(book.getAuthor().getId())
                .total_pages(book.getTotal_pages())
                .title(book.getTitle())
                .build();
    }
}
