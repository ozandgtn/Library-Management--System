package com.ozandgtn.libraryManagement.Business;

import java.util.List;

import com.ozandgtn.libraryManagement.Entities.Book;

public interface IBookService {

	List<Book> getAll();
	void add (Book book);
	void update (Book book);
	void delete (Book book);
	Book gtById(int id);
	
}
