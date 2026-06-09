package com.testcontainers.practice.demo.dto.request;


import com.testcontainers.practice.demo.exception.Messages;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateBookDto(

        @NotNull(message = Messages.EMPTY_TITLE)
        String title,

        @NotNull(message = Messages.EMPTY_AUTHOR)
        String author,

        @Min(value = 0L, message = Messages.NEGATIVE_PRICE)
        @NotNull(message = Messages.EMPTY_PRICE)
        Double price
) {}