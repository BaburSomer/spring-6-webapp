package com.babsom.spring_6_webapp.service;

import com.babsom.spring_6_webapp.domain.Author;

public interface AuthorService {

	Iterable<Author> findAll();

}
