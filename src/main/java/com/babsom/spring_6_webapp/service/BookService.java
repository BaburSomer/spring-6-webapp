package com.babsom.spring_6_webapp.service;

import com.babsom.spring_6_webapp.domain.Book;

public interface BookService {

	Iterable<Book> findAll();

}
