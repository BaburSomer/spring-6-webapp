package com.babsom.spring_6_webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.babsom.spring_6_webapp.service.AuthorService;

@Controller
public class AuthorController {
	
	private final AuthorService service;
	
	
	public AuthorController(AuthorService service) {
		super();
		this.service = service;
	}


	@GetMapping("/authors")
	public String getBooks (Model model) {
		
		model.addAttribute("authors", service.findAll());
		return "authors";
	}
}
