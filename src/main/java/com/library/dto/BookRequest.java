package com.library.dto;

import java.util.Date;

public class BookRequest {
    private String title;
    private String author;
    private String imageUrl;
    private Integer price;
    private Date publishedDate;

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Integer getPrice() {
        return price;
    }

    public Date getPublishedDate() {
        return publishedDate;
    }
}
