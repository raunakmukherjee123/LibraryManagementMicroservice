package com.example.AuthorMS.service.service_impl;

import com.example.AuthorMS.dto.request.BookRequest;
import com.example.AuthorMS.dto.response.BookResponse;
import com.example.AuthorMS.dto.response.PageResponse;
import com.example.AuthorMS.exception_handling.AuthorNotFoundException;
import com.example.AuthorMS.exception_handling.BookNotFoundException;
import com.example.AuthorMS.mapper.BookMapper;
import com.example.AuthorMS.models.Author;
import com.example.AuthorMS.models.Book;
import com.example.AuthorMS.projections.AuthorProjections;
import com.example.AuthorMS.projections.BookProjections;
import com.example.AuthorMS.repository.AuthorRepository;
import com.example.AuthorMS.repository.BookRepository;
import com.example.AuthorMS.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponse add(BookRequest bookRequest) {
        Book book=new Book();

        book.setGenre(bookRequest.getGenre());
        book.setTitle(bookRequest.getTitle());
        book.setPrice(bookRequest.getPrice());
        book.setIsIssued(bookRequest.getIsIssued());
        book.setTotalPages(bookRequest.getTotalPages());

        AuthorProjections authorProjection=authorRepository.findAuthorProjectionById(bookRequest.getAuthorId());

         if(authorProjection==null)
         {
             throw new AuthorNotFoundException("No author found of id = "+bookRequest.getAuthorId());
         }

         Author author=new Author();

         author.setEmailId(authorProjection.getEmailId());
         author.setTotal_books(authorProjection.getTotal_books());
         author.setAge(authorProjection.getAge());
         author.setName(authorProjection.getName());
         author.setRating(authorProjection.getRating());

        book.setAuthor(author);

        Book savedBook=bookRepository.save(book);

        return BookResponse.builder()
                .genre(savedBook.getGenre())
                .price(savedBook.getPrice())
                .title(savedBook.getTitle())
                .totalPages(savedBook.getTotalPages())
                .authorId(savedBook.getAuthor().getId())
                .isIssued(savedBook.getIsIssued())
                .build();
    }

    @Override
    public BookResponse getBookById(Integer id) {
        Book book=bookRepository.findById(id)
                .orElseThrow(()->new BookNotFoundException("No book found of this id"));

        return BookResponse.builder()
                .isIssued(book.getIsIssued())
                .genre(book.getGenre())
                .price(book.getPrice())
                .authorId(book.getAuthor().getId())
                .totalPages(book.getTotalPages())
                .title(book.getTitle())
                .build();
    }

    @Override
    public PageResponse<?> getAllBooks(int pageNo, int pageSize, String sortBy) {
        Pageable pageable= PageRequest.of(pageNo,pageSize, Sort.by(sortBy));

        Page<BookProjections> page=bookRepository.findAllBook(pageable);

        List<BookProjections> bookProjectionsList=page.getContent();

        List<BookResponse> bookResponseList=bookProjectionsList.stream()
                .map(bookProjections -> bookMapper.BookProjectionToBookResponse(bookProjections))
                .collect(Collectors.toList());

        return PageResponse.builder()

                .build();
    }
}
