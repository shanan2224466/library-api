package com.library.dao;

import com.library.dto.BookRequest;
import com.library.model.Book;

public interface BookDao {
    Book getBookById(Integer id);
    Integer createBook(BookRequest bookRequest);
    Book updateBook(Integer id, BookRequest bookRequest);
    void deleteBook(Integer id);
}