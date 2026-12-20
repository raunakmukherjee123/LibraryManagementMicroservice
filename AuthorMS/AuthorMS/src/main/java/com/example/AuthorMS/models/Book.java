package com.example.AuthorMS.models;

import com.example.AuthorMS.enums.Genre;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String title;

    private Integer total_pages;

    private  Boolean isIssued;

    @Enumerated(value = EnumType.STRING)
    private Genre genre;

    private Integer price;

    @JoinColumn
    @ManyToOne
    private Author author;//foreign key should only be added in child class
}
