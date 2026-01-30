

package com.example.demo;

public class Book {
    private String id;
    private String title;
    private String author;

    // Cần có Constructor không tham số để Spring Boot chuyển đổi JSON dễ dàng
    public Book() {}

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    // Getters và Setters (Bắt buộc phải có để Spring hiển thị được dữ liệu)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}