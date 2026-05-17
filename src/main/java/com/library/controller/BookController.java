package com.library.controller;

import org.springframework.web.bind.annotation.RestController;

import com.library.dto.BookRequest;
import com.library.model.Book;
import com.library.service.BookService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books/{book_id}")
    public ResponseEntity<Book> getBook(@PathVariable Integer book_id) {
        Book book = bookService.getBookById(book_id);

        if (book != null) {
            return ResponseEntity.status(HttpStatus.OK).body(book);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/books")
    public ResponseEntity<Book> createBook(@RequestBody BookRequest bookRequest) {
        Integer id = bookService.createBook(bookRequest);
        Book book = bookService.getBookById(id);

        if (book != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(book);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/books/{book_id}")
    public ResponseEntity<Book> updateBook(@PathVariable Integer book_id, @RequestBody BookRequest bookRequest) {
        Book book = bookService.getBookById(book_id);

        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        book = bookService.updateBook(book_id, bookRequest);
        
        if (book != null) {
            return ResponseEntity.status(HttpStatus.OK).body(book);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/books/{book_id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer book_id) {
        bookService.deleteBook(book_id);
        
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
