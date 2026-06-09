package com.testcontainers.practice.demo.repository;

import com.testcontainers.practice.demo.model.BookModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends MongoRepository<BookModel, String> {}
