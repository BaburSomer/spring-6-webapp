package com.babsom.spring_6_webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.babsom.spring_6_webapp.service.BookService;

@Controller
public class BookController {
	
	private final BookService service;
	
	
	public BookController(BookService service) {
		super();
		this.service = service;
	}


	@GetMapping("/books")
	public String getBooks (Model model) {
		
		model.addAttribute("books", service.findAll());
		return "books";
	}
}
