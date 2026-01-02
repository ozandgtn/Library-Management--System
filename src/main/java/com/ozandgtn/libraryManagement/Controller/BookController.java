package com.ozandgtn.libraryManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.libraryManagement.Business.IBookService;
import com.ozandgtn.libraryManagement.Entities.Book;

@RestController
@RequestMapping("/api/books")
public class BookController {
	
	private IBookService bookService ; 
	
	@Autowired
	public BookController(IBookService bookService) {
		this.bookService=bookService;
	}
	
	@GetMapping
	public List<Book> getAll(){
		return bookService.getAll();
	}
	@PostMapping
	public void add (@RequestBody Book book) {
		bookService.add(book);
	}
	@PutMapping
	public void update (@RequestBody Book book) {
		bookService.update(book);
	}
	@DeleteMapping
	public void delete (@RequestBody Book book) {
		bookService.delete(book);
	}
	@GetMapping("/{id}")
	public Book getById (@PathVariable int id ) {
		return bookService.gtById(id);
	}

}
