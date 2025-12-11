package com.babsom.spring_6_webapp.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.babsom.spring_6_webapp.domain.Author;
import com.babsom.spring_6_webapp.domain.Book;
import com.babsom.spring_6_webapp.domain.Publisher;
import com.babsom.spring_6_webapp.repository.AuthorRepository;
import com.babsom.spring_6_webapp.repository.BookRepository;
import com.babsom.spring_6_webapp.repository.PublisherRepository;

@Component
public class BootStrapData implements CommandLineRunner {
	private final AuthorRepository authorRepository;
	private final BookRepository bookRepository;
	private final PublisherRepository publisherRepository;
	
	
	public BootStrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
		super();
		this.authorRepository = authorRepository;
		this.bookRepository = bookRepository;
		this.publisherRepository = publisherRepository;
	}


	@Override
	public void run(String... args) throws Exception {
		Author atay = new Author("Oğuz", "Atay");
		Book b1 = new Book("Tutunamayanlar", "654564515445415646456");
		Book b2 = new Book("Bir Bilimadamının Romanı", "1316548979845");
		atay.addBook(b1);
		atay.addBook(b2);
		
		authorRepository.save(atay);
		bookRepository.save(b1);
		bookRepository.save(b2);
		
		Author rod = new Author("Rod", "Johnson");
		Book noEJB = new Book("J2EE Development without EJB", "8798454894564658");
		rod.addBook(noEJB);
		authorRepository.save(rod);
		bookRepository.save(noEJB);
		
		
		Publisher publisher = new Publisher("May Yayınevi", "Bağdat Caddesi", "İstanbul", "", "34568");
		b1.setPublisher(publisher);
		b2.setPublisher(publisher);
		noEJB.setPublisher(publisher);
		publisherRepository.save(publisher);
		
		System.out.println("Started in BootStrap");
		System.out.println("Number of authors " + authorRepository.count());
		System.out.println("Number of book " + bookRepository.count());
		System.out.println("Number of publishers " + publisherRepository.count());
		System.out.println("Number of books of the publishers " + publisher.getBooks().size());
	}
}