package com.babsom.spring_6_webapp.service.impl;

import org.springframework.stereotype.Service;

import com.babsom.spring_6_webapp.domain.Author;
import com.babsom.spring_6_webapp.repository.AuthorRepository;
import com.babsom.spring_6_webapp.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

	private final AuthorRepository repository;

	public AuthorServiceImpl(AuthorRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
	public Iterable<Author> findAll() {
		return repository.findAll();
	}
}