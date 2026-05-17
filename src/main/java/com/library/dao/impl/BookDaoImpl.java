package com.library.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import com.library.dao.BookDao;
import com.library.dto.BookRequest;
import com.library.model.Book;
import com.library.rowmapper.BookRowMapper;

@Component
public class BookDaoImpl implements BookDao{
    
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public Book getBookById(Integer id) {
        String sql = "SELECT book_id, title, author, image_url, price, published_date, created_date, last_modified_date " + "FROM book WHERE book_id = :bookId";
        
        Map<String, Object> map = new HashMap<>();
        map.put("bookId", id);
        
        List<Book> list = namedParameterJdbcTemplate.query(sql, map, new BookRowMapper());

        if (list.size() > 0) {
            return list.get(0);
        } else {
            return null;
        }
    }

    @Override
    public Integer createBook(BookRequest bookRequest) {
        String sql = "INSERT INTO book (title, author, image_url, price, published_date, created_date, last_modified_date) " + "VALUES (:title, :author, :imageUrl, :price, :publishedDate, :createdDate, :lastModifiedDate)";

        Map<String, Object> map = new HashMap<>();
        map.put("title", bookRequest.getTitle());
        map.put("author", bookRequest.getAuthor());
        map.put("imageUrl", bookRequest.getImageUrl());
        map.put("price", bookRequest.getPrice());
        map.put("publishedDate", bookRequest.getPublishedDate());

        Date now = new Date();
        map.put("createdDate", now);
        map.put("lastModifiedDate", now);

        KeyHolder keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, new MapSqlParameterSource(map), keyHolder);
        
        return keyHolder.getKey().intValue();
    }

    @Override
    public Book updateBook(Integer id, BookRequest bookRequest) {
        String sql = "UPDATE book SET title = :title, author = :author, image_url = :imageUrl, price = :price, published_date = :publishedDate, last_modified_date = :lastModifiedDate WHERE book_id = :bookId";

        Map<String, Object> map = new HashMap<>();
        map.put("bookId", id);
        map.put("title", bookRequest.getTitle());
        map.put("author", bookRequest.getAuthor());
        map.put("imageUrl", bookRequest.getImageUrl());
        map.put("price", bookRequest.getPrice());
        map.put("publishedDate", bookRequest.getPublishedDate());
        
        map.put("lastModifiedDate", new Date());

        namedParameterJdbcTemplate.update(sql, map);
        return getBookById(id);
    }

    @Override
    public void deleteBook(Integer id) {
        String sql = "DELETE FROM book WHERE book_id = :bookId";

        Map<String, Object> map = new HashMap<>();
        map.put("bookId", id);

        namedParameterJdbcTemplate.update(sql, map);
    }
}
