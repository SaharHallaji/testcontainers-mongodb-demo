package com.testcontainers.practice.demo.service.interfaces;

import com.testcontainers.practice.demo.dto.request.BookInfoDto;
import com.testcontainers.practice.demo.dto.response.BookDto;

import java.util.List;

public interface BookService {

    BookDto create(BookInfoDto request);

    BookDto getById(String id);

    List<BookDto> getAll();

    BookDto update(String id, BookInfoDto request);

    void deleteById(String bookId);
}
