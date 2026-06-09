package com.testcontainers.practice.demo.helper;

import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.model.BookModel;

public class BookHelper {

    public static BookDto mapToDto(BookModel book) {

        return BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .build();
    }
}
