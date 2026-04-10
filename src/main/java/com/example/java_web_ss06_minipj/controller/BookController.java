package com.example.java_web_ss06_minipj.controller;

import com.example.java_web_ss06_minipj.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
@Controller
public class BookController {
    private List<Book> books = List.of(
            new Book(1, "Java Core", "Nguyễn Trí Tức", 200000),
            new Book(2, "Spring MVC", "Lê Anh Đức", 360000),
            new Book(3, "Hibernate", "Nguyễn Công Vinh", 180000),
            new Book(4, "Docker", "Ma Lễ Thanh", 120000)
    );

    @GetMapping("/books")
    public String list(Model model) {
        model.addAttribute("books", books);
        model.addAttribute("title", "Danh sách các cuốn sách");
        return "books";
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable int id, Model model) {
        Book book = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        model.addAttribute("book", book);
        model.addAttribute("title", "Chi tiết các cuốn sách");
        return "book-detail";
    }
}