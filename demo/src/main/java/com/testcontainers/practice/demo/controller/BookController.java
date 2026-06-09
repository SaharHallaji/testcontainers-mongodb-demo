package com.testcontainers.practice.demo.controller;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto create(
            @RequestBody CreateBookDto request
    ) {

        log.info(
                "Received create book request with title={}",
                request.title()
        );

        return service.create(request);
    }
}