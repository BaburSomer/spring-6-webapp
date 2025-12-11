package com.babsom.spring_6_webapp.service.impl;

import org.springframework.stereotype.Service;

import com.babsom.spring_6_webapp.domain.Book;
import com.babsom.spring_6_webapp.repository.BookRepository;
import com.babsom.spring_6_webapp.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	private final BookRepository repository;

	public BookServiceImpl(BookRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
	public Iterable<Book> findAll() {
		return repository.findAll();
	}
}