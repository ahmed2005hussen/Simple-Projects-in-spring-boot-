package com.ahmed.project1.controller;

import com.ahmed.project1.entity.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final List<Book> books = new ArrayList<>();

    public BookController(){
        books.addAll(List.of(
                new Book("Spring Boot", "Ahmed Hussein", "Learning"),
                new Book("Java", "Ahmed", "Learning"),
                new Book("Harry Potter", "Pa", "adventure")
                ));
    }

    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String category) {

        if(category == null ) {
            return books;
        }

        return books.stream().filter(book -> book.getCategory().equalsIgnoreCase(category)).toList();
    }

    @GetMapping("/{title}")
    public Book getBook(@PathVariable String title){

       return books.stream().filter(book -> book.getTitle().equalsIgnoreCase(title))
               .findFirst().orElse(null);
    }


    @PostMapping
    public void addBook(@RequestBody Book newBook ){
        boolean isNewBook = books.stream()
                .noneMatch(book -> book.getTitle().equalsIgnoreCase(newBook.getTitle()));


        if(isNewBook){
            books.add(newBook);
        }
    }

    @PutMapping("/{title}")
    public void updateBook(@PathVariable String title , @RequestBody Book book){

        for(int i = 0 ; i < books.size(); i++){
            if(books.get(i).getTitle().equalsIgnoreCase(title)){
                books.set(i,book);
                return;
            }
        }

    }

    @DeleteMapping("/{title}")
    public void deleteBook(@PathVariable String title ){
        books.removeIf(book->book.getTitle().equalsIgnoreCase(title));
    }

}
