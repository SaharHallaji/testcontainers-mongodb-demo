package com.testcontainers.practice.demo;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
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

        CreateBookDto request =
                new CreateBookDto(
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

        Optional<BookModel> savedBook =
                repository.findById(result.getId());

        assertTrue(savedBook.isPresent());
    }


    @Test
    void shouldGetBookByIdSuccessfully() {

        CreateBookDto request = new CreateBookDto(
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

        bookService.create(new CreateBookDto("Clean Code", "Robert Martin", 45.00));
        bookService.create(new CreateBookDto("DDD", "Eric Evans", 50.00));

        List<BookDto> result = bookService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());
    }
}
