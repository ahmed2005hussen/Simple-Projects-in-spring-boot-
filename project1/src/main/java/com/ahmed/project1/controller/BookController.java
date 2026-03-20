package com.ahmed.project1.controller;

import com.ahmed.project1.entity.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {
    private final List<Book> books = new ArrayList<>();

    public BookController(){
        books.addAll(List.of(
                new Book("Spring Boot", "Ahmed Hussein", "Learning"),
                new Book("Java", "Ahmed", "Learning"),
                new Book("Harry Potter", "Pa", "adventure")
                ));
    }

    @GetMapping("/api/books")
    public List<Book> getBooks() {

        return books;
    }

    @GetMapping("/api/books/{title}")
    public Book getBook(@PathVariable String title){

       return books.stream().filter(book -> book.getTitle().equalsIgnoreCase(title))
               .findFirst().orElse(null);
    }

}
