package com.testcontainers.practice.demo.service.implementations;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.exception.DatabaseOperationException;
import com.testcontainers.practice.demo.exception.Messages;
import com.testcontainers.practice.demo.exception.ResourceNotFoundException;
import com.testcontainers.practice.demo.helper.BookHelper;
import com.testcontainers.practice.demo.repository.BookRepository;
import com.testcontainers.practice.demo.service.interfaces.BookService;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.testcontainers.practice.demo.model.BookModel;

import java.util.List;


@Slf4j
@Service
@AllArgsConstructor
public class BookServiceImp implements BookService {

    private final BookRepository repository;

    @Override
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


    @Override
    public BookDto getById(String id) {

        log.info("Fetching bookModel with id={}", id);

        try {

            BookModel bookModel = repository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    Messages.BOOK_NOT_FOUND
                            )
                    );

            log.info("BookModel found successfully with id={}", id);

            return BookHelper.mapToDto(bookModel);

        } catch (DataAccessException ex) {

            log.error(
                    "Database error occurred while fetching bookModel with id={}",
                    id,
                    ex
            );

            throw new DatabaseOperationException(
                    Messages.FETCH_FAILED,
                    ex
            );
        }
    }


    @Override
    public List<BookDto> getAll() {

        log.info("Fetching all books from database");

        try {

            List<BookModel> books = repository.findAll();

            log.info("Successfully fetched {} books", books.size());

            return books.stream()
                    .map(BookHelper::mapToDto)
                    .toList();

        } catch (DataAccessException ex) {

            log.error("Database error occurred while fetching all books", ex);

            throw new DatabaseOperationException(
                    Messages.FETCH_FAILED,
                    ex
            );
        }
    }
}