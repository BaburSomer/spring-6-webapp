package com.babsom.spring_6_webapp.repository;

import org.springframework.data.repository.CrudRepository;

import com.babsom.spring_6_webapp.domain.Book;

public interface BookRepository extends CrudRepository<Book, Long> {

}
