package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ozandgtn.libraryManagement.DataAccess.BookRepository; 

import com.ozandgtn.libraryManagement.Entities.Book;
@Service
public class BookManager implements IBookService{
	
	private BookRepository bookRepository;
	
		
	public BookManager(BookRepository bookRepository) {
		this.bookRepository=bookRepository ;
	}

	@Override
	public List<Book> getAll() {
		return this.bookRepository.findAll();
	}

	@Override
	public void add(Book book) {
		this.bookRepository.save(book);
	}

	@Override
	public void update(Book book) {
		this.bookRepository.save(book);
	}

	@Override
	public void delete(Book book) {	
		this.bookRepository.delete(book);
	}

	@Override
	public Book gtById(int id) {
		return this.bookRepository.findById(id).orElse(null) ;
	}
	

}
