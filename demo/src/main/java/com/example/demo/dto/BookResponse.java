package com.example.demo.dto;

public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private int yearPublished;

    public BookResponse() {
    }

    public BookResponse(Long id, String title, String author, int yearPublished) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYearPublished() {
        return yearPublished;
    }
}