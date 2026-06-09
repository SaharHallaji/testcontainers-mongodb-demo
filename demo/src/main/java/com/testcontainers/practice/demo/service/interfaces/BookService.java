package com.testcontainers.practice.demo.service.interfaces;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;

public interface BookService {

    BookDto create(CreateBookDto request);

    BookDto getById(String id);

}
