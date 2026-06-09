package com.testcontainers.practice.demo.service;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.exception.DatabaseOperationException;
import com.testcontainers.practice.demo.exception.Messages;
import com.testcontainers.practice.demo.helper.BookHelper;
import com.testcontainers.practice.demo.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.testcontainers.practice.demo.model.BookModel;



@Slf4j
@Service
@AllArgsConstructor
public class BookService {

    private final BookRepository repository;

    public BookDto create(CreateBookDto request) {

        log.info("Creating new bookModel with title={}", request.title());

        BookModel bookModel = new BookModel();
        bookModel.setTitle(request.title());
        bookModel.setAuthor(request.author());
        bookModel.setPrice(request.price());

        try {

            BookModel savedBookModel = repository.save(bookModel);

            log.info(
                    "BookModel created successfully with id={}",
                    savedBookModel.getId()
            );

            return BookHelper.mapToDto(savedBookModel);

        } catch (DataAccessException ex) {

            log.error(
                    "Database error occurred while saving bookModel with title={}",
                    request.title(),
                    ex
            );

            throw new DatabaseOperationException(
                    Messages.SAVE_FAILED,
                    ex
            );
        }
    }



}