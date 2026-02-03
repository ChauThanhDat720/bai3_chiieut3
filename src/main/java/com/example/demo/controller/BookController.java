package com.example.demo.controller;

import com.example.demo.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {

    private final List<Book> listBooks = new ArrayList<>();

    public BookController() {
        // Khởi tạo dữ liệu mẫu giống trong hình
        listBooks.add(new Book(1L, "Spring boot", "Huy Cuong"));
        listBooks.add(new Book(2L, "Spring Boot V2", "Anh"));
    }

    // 1. Xem danh sách
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", listBooks);
        return "list";
    }

    // 2. Giao diện thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add";
    }

    // 3. Xử lý lưu thêm mới
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        Long newId = listBooks.stream()
                .mapToLong(b -> b.getId())
                .max()
                .orElse(0L) + 1;
        book.setId(newId);
        listBooks.add(book);
        return "redirect:/books";
    }

    // 4. Giao diện sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Book> book = listBooks.stream().filter(b -> b.getId().equals(id)).findFirst();
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "edit";
        }
        return "redirect:/books";
    }

    // 5. Xử lý cập nhật
    @PostMapping("/edit")
    public String editBook(@ModelAttribute Book book) {
        listBooks.stream()
                .filter(b -> b.getId().equals(book.getId()))
                .findFirst()
                .ifPresent(b -> {
                    b.setTitle(book.getTitle());
                    b.setAuthor(book.getAuthor());
                });
        return "redirect:/books";
    }

    // 6. Xử lý xóa
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        listBooks.removeIf(b -> b.getId().equals(id));
        return "redirect:/books";
    }
}