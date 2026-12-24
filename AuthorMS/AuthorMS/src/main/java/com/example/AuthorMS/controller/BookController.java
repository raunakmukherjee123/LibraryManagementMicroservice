package com.example.AuthorMS.controller;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.APIResponse;
import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/book")
public class BookController {
    private final BookService bookService;

    @PostMapping("/add")
    public ResponseEntity<?> addBook(@RequestBody BookRequest bookRequest) {
        BookResponse bookResponse=bookService.add(bookRequest);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("Book has been added")
                .data(bookResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable("id") Integer id)
    {
        BookResponse bookResponse=bookService.getBookById(id);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.OK)
                .status(HttpStatus.OK.value())
                .message("Book data of id = "+id+" has been fetched")
                .data(bookResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }
}
