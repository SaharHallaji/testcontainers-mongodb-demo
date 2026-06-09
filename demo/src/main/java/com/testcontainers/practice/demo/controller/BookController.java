package com.testcontainers.practice.demo.controller;

import com.testcontainers.practice.demo.dto.request.BookInfoDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.service.interfaces.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto create(
            @RequestBody BookInfoDto request
    ) {

        log.info("Received create book request with title={}", request.title());

        return service.create(request);
    }


    @GetMapping("/{bookId}")
    @ResponseStatus(HttpStatus.OK)
    public BookDto getById(@PathVariable String bookId) {

        log.info("Received get book request with id={}", bookId);

        return service.getById(bookId);
    }


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookDto> getAll() {

        log.info("Received request to fetch all books");

        return service.getAll();
    }


    @PutMapping("/{bookId}")
    @ResponseStatus(HttpStatus.OK)
    public BookDto update(
            @PathVariable String bookId,
            @RequestBody BookInfoDto request
    ) {

        log.info("Received update book request for id={}", bookId);

        return service.update(bookId, request);
    }


    @DeleteMapping("/{bookId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable String bookId) {

        log.info("Received delete book request with id={}", bookId);

        service.deleteById(bookId);
    }
}