package com.example.AuthorMS.service;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.BookResponse;

public interface BookService {
    BookResponse add(BookRequest bookRequest);

    BookResponse getBookById(Integer id);
}
