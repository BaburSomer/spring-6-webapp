package com.babsom.spring_6_webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.babsom.spring_6_webapp.repository.BookRepository;

@Controller
public class BookController {
	
	private final BookRepository repository;
	
	
	public BookController(BookRepository repository) {
		super();
		this.repository = repository;
	}


	@GetMapping("/books")
	public String getBooks (Model model) {
		
		model.addAttribute("books", repository.findAll());
		return "books/list";
	}
}
