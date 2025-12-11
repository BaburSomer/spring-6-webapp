package com.babsom.spring_6_webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.babsom.spring_6_webapp.repository.AuthorRepository;

@Controller
public class AuthorController {
	
	private final AuthorRepository repository;
	
	
	public AuthorController(AuthorRepository repository) {
		super();
		this.repository = repository;
	}


	@GetMapping("/authors")
	public String getBooks (Model model) {
		
		model.addAttribute("authors", repository.findAll());
		return "authors/list";
	}
}
