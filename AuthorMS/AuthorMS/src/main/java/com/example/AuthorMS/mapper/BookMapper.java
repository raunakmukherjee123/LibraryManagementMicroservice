package com.example.AuthorMS.mapper;

import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.projections.BookProjections;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookResponse BookProjectionToBookResponse(BookProjections bookProjections)
    {
        return BookResponse.builder()
                .title(bookProjections.getTitle())
                .genre(bookProjections.getGenre())
                .price(bookProjections.getPrice())
                .totalPages(bookProjections.getTotalPages())
                .isIssued(bookProjections.getIsIssued())
                .build();
    }
}
