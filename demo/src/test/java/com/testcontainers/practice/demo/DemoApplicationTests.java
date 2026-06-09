package com.testcontainers.practice.demo;

import com.testcontainers.practice.demo.dto.request.BookInfoDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.exception.NotFoundException;
import com.testcontainers.practice.demo.model.BookModel;
import com.testcontainers.practice.demo.repository.BookRepository;
import com.testcontainers.practice.demo.service.interfaces.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private BookRepository repository;

    @Autowired
    private BookService bookService;

    @BeforeEach
    void cleanDatabase() {
        repository.deleteAll();
    }

    @Test
    void shouldCreateBookSuccessfully() {

        BookInfoDto request = new BookInfoDto(
                "Clean Code",
               "Robert Martin",
               45.00
        );

        BookDto result = bookService.create(request);

        assertNotNull(result);
        assertNotNull(result.getId());

        assertEquals(
                "Clean Code",
                result.getTitle()
        );

        Optional<BookModel> savedBook = repository.findById(result.getId());

        assertTrue(savedBook.isPresent());
    }


    @Test
    void shouldGetBookByIdSuccessfully() {

        BookInfoDto request = new BookInfoDto(
                "Clean Code",
                "Robert Martin",
                45.00
        );

        BookDto created = bookService.create(request);

        BookDto result = bookService.getById(created.getId());

        assertNotNull(result);
        assertEquals(created.getId(), result.getId());
        assertEquals("Clean Code", result.getTitle());
    }


    @Test
    void shouldReturnAllBooks() {

        bookService.create(new BookInfoDto("Clean Code", "Robert Martin", 45.00));
        bookService.create(new BookInfoDto("DDD", "Eric Evans", 50.00));

        List<BookDto> result = bookService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());
    }


    @Test
    void shouldUpdateBookSuccessfully() {

        BookDto created = bookService.create(new BookInfoDto("Clean Code", "Robert Martin", 45.00));

        BookInfoDto updateRequest = new BookInfoDto("Clean Code Updated", "Robert C. Martin", 55.00);

        BookDto updated = bookService.update(created.getId(), updateRequest);

        assertNotNull(updated);
        assertEquals(created.getId(), updated.getId());
        assertEquals("Clean Code Updated", updated.getTitle());
        assertEquals("Robert C. Martin", updated.getAuthor());
        assertEquals(55.00, updated.getPrice());

    }


    @Test
    void shouldDeleteBookByIdSuccessfully() {

        BookInfoDto request = new BookInfoDto(
                "Clean Code",
                "Robert Martin",
                45.00
        );

        BookDto created = bookService.create(request);

        assertNotNull(created);
        assertNotNull(created.getId());

        bookService.deleteById(created.getId());

        Optional<BookModel> deleted = repository.findById(created.getId());

        assertTrue(deleted.isEmpty());
    }


    @Test
    void shouldThrowExceptionWhenDeletingNonExistingBook() {

        String fakeId = "non-existent-id";

        assertThrows(NotFoundException.class, () -> bookService.deleteById(fakeId));
    }

}
