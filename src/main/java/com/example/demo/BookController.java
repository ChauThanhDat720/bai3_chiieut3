package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    public BookController() {
        // Dữ liệu mẫu ban đầu
        books.add(new Book("1", "Lập trình Java", "Nguyễn Văn A"));
        books.add(new Book("2", "Spring Boot cơ bản", "Trần Thị B"));
    }

    // [GET] Lấy danh sách tất cả sách
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // [GET] Lấy sách theo ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable String id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // [POST] Thêm sách mới
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        books.add(book);
        return book;
    }

    // [PUT] Cập nhật thông tin sách
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(id)) {
                books.set(i, updatedBook);
                return updatedBook;
            }
        }
        return null;
    }

    // [DELETE] Xóa sách theo ID
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable String id) {
        books.removeIf(b -> b.getId().equals(id));
        return "Đã xóa sách có ID: " + id;
    }
}