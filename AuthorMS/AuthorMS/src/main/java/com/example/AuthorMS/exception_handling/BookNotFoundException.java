package com.example.AuthorMS.exception_handling;

public class BookNotFoundException extends RuntimeException{
    public BookNotFoundException(String msg)
    {
        super(msg);
    }
}
