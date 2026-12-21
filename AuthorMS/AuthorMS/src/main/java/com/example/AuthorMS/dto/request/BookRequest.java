package com.example.AuthorMS.dto.request;

import com.example.AuthorMS.enums.Genre;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@Builder
public class BookRequest {
    private String title;

    private Integer total_pages;

    private  Boolean isIssued;

    private Genre genre;

    private Integer price;

    private Integer authorId;
}
