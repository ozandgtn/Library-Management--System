package com.ozandgtn.libraryManagement.DataAccess;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ozandgtn.libraryManagement.Entities.Book;


public interface BookRepository  extends JpaRepository <Book, Integer>{

}
