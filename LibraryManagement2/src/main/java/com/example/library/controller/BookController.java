package com.example.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.library.entity.Book;
import com.example.library.service.BookService;

@Controller
public class BookController {
@Autowired
BookService bookService;

@GetMapping("/book/add")
public String addBookPage() {
	return "add-book";
}
@PostMapping("/book/save")
public String saveBook(@ModelAttribute Book book) {
	bookService.saveBook(book);
	return "redirect:/book/list";
}
@GetMapping("/book/list")
public String getAllBook(Model model) {
	List<Book> books = bookService.getAllBooks();
	model.addAttribute("books", books);
	return "book-list";
}
// Delete Book
@GetMapping("/book/delete/{id}")
public String deleteBook(@PathVariable Integer id) {

	bookService.deleteBook(id);

    return "redirect:/book/list";
}
}
