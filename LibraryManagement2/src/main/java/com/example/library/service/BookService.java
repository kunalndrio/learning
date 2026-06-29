package com.example.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;

@Service
public class BookService {
@Autowired
private BookRepository bookRepository;

// save
public void saveBook(Book book) {
	bookRepository.save(book);
}

// getAll

public List<Book> getAllBooks(){
	return bookRepository.findAll();
}

public Book getBookById(Integer id) {
	return bookRepository.findById(id).orElse(null);
}

public void deleteBook(Integer id) {
	bookRepository.deleteById(id);
}
}
