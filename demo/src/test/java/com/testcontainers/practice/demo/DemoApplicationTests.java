package com.testcontainers.practice.demo;

import com.testcontainers.practice.demo.dto.request.CreateBookDto;
import com.testcontainers.practice.demo.dto.response.BookDto;
import com.testcontainers.practice.demo.model.BookModel;
import com.testcontainers.practice.demo.repository.BookRepository;
import com.testcontainers.practice.demo.service.implementations.BookServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private BookRepository repository;

    @Autowired
    private BookServiceImp bookServiceImp;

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

        BookDto result = bookServiceImp.create(request);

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

        BookDto created = bookServiceImp.create(request);

        BookDto result = bookServiceImp.getById(created.getId());

        assertNotNull(result);
        assertEquals(created.getId(), result.getId());
        assertEquals("Clean Code", result.getTitle());
    }

}
