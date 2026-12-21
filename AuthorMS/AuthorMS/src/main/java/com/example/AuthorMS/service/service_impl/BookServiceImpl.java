package com.example.AuthorMS.service.service_impl;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.models.Book;
import com.example.AuthorMS.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final

    @Override
    public BookResponse add(BookRequest bookRequest) {
        Book book=new Book();

        book.setGenre(bookRequest.getGenre());
        book.setTitle(bookRequest.getTitle());
        book.setPrice(bookRequest.getPrice());
        book.setIsIssued(bookRequest.getIsIssued());
        book.setTotal_pages(bookRequest.getTotal_pages());


    }
}
