package com.example.AuthorMS.controller;

import com.example.AuthorMS.dto.request.AuthorEmail;
import com.example.AuthorMS.dto.request.AuthorRequest;
import com.example.AuthorMS.dto.request.AuthorUpdate;
import com.example.AuthorMS.dto.response.APIResponse;
import com.example.AuthorMS.dto.response.AuthorResponse;
import com.example.AuthorMS.dto.response.PageResponse;
import com.example.AuthorMS.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/author")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/add")
    public ResponseEntity<?> addAuthor(@RequestBody @Valid AuthorRequest authorRequest)
    {
        AuthorResponse authorResponse=authorService.add(authorRequest);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("Author has been added")
                .data(authorResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllAuthors(
            @RequestParam(value = "pageNo",defaultValue = "0",required = false) int pageNo,
            @RequestParam(value = "pageSize",defaultValue = "10",required = false) int pageSize,
            @RequestParam(value = "sortBy",defaultValue = "id",required = false) String sortBy
    )
    {
        PageResponse<?> pageResponse=authorService.getAllAuthors(pageNo,pageSize,sortBy);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("All the authors info")
                .data(pageResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable("id") Integer id)
    {
      AuthorResponse authorResponse=authorService.findById(id);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("Data of Author of id = "+id+" has been fetched")
                .data(authorResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @GetMapping("/{name}")
    public ResponseEntity<?> getAuthorByName(@PathVariable("name") String name)
    {
        AuthorResponse authorResponse=authorService.findByName(name);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("Data of Author of name = "+name+" has been fetched")
                .data(authorResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @GetMapping("/{emailId}")
    public ResponseEntity<?> getAuthorByEmailId(@PathVariable("emailId") String emailId)
    {
        AuthorResponse authorResponse=authorService.findByEmailId(emailId);

        APIResponse apiResponse=APIResponse.builder()
                .code(HttpStatus.CREATED)
                .status(HttpStatus.CREATED.value())
                .message("Data of Author of email id = "+emailId+" has been fetched")
                .data(authorResponse)
                .success(true)
                .timestamp(Instant.now())
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthorById(@PathVariable("id") Integer id)
    {
        AuthorResponse authorResponse=authorService.deleteAuthorById(id);

        APIResponse apiResponse=APIResponse.builder()
                .timestamp(Instant.now())
                .success(true)
                .code(HttpStatus.OK)
                .status(HttpStatus.OK.value())
                .message("Author of id = "+id+" has been deleted from database")
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUserById(@RequestBody AuthorUpdate authorUpdate,@PathVariable("id") Integer id)
    {
        AuthorResponse authorResponse=authorService.updateById(authorUpdate,id);

        APIResponse apiResponse=APIResponse.builder()
                .timestamp(Instant.now())
                .success(true)
                .code(HttpStatus.OK)
                .status(HttpStatus.OK.value())
                .data(authorResponse)
                .message("Author of id = "+id+" has been updated")
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @PatchMapping("update/{id}")
    public ResponseEntity<?> updateAuthorEmailById(@PathVariable("id") Integer id, @RequestBody
                                                   AuthorEmail authorEmail)
    {
        AuthorResponse authorResponse = authorService.updateEmailById(id,authorEmail);

        APIResponse apiResponse=APIResponse.builder()
                .timestamp(Instant.now())
                .success(true)
                .code(HttpStatus.OK)
                .status(HttpStatus.OK.value())
                .data(authorResponse)
                .message("Email of author id = "+id+" has been updated")
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }
}
