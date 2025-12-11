package com.babsom.spring_6_webapp.repository;

import org.springframework.data.repository.CrudRepository;

import com.babsom.spring_6_webapp.domain.Author;

public interface AuthorRepository extends CrudRepository<Author, Long> {

}
