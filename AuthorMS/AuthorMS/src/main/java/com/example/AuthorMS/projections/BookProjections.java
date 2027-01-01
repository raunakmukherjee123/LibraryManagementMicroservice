package com.example.AuthorMS.projections;

import com.example.AuthorMS.enums.Genre;

public interface BookProjections {
    public String getTitle();

    public Integer getTotalPages();

    public Boolean getIsIssued();

    public Genre getGenre();

    public Integer getPrice();
}
