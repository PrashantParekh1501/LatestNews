package com.example.LatestNews.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;


public class Article {

    private String author;
    private String title;

    public Article() {}

    public Article(String author, String title) {
        this.author = author;
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {     // <--- correct
        return title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTitle(String title) {     // <--- correct
        this.title = title;
    }
}