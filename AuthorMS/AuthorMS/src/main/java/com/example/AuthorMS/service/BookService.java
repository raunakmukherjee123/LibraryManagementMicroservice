package com.example.AuthorMS.service;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.dto.response.PageResponse;

public interface BookService {
    BookResponse add(BookRequest bookRequest);

    BookResponse getBookById(Integer id);

    PageResponse<?> getAllBooks(int pageNo, int pageSize, String sortBy);
}
