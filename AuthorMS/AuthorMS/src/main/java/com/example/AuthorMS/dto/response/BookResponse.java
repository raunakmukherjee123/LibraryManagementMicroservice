package com.example.AuthorMS.dto.response;

import com.example.AuthorMS.enums.Genre;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookResponse {
    private String title;

    private Integer total_pages;

    private  Boolean isIssued;

    private Genre genre;

    private Integer price;

    private Integer authorId;
}
