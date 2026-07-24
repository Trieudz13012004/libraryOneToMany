package com.example.libraryOneToMany.controller;

import com.example.libraryOneToMany.DTO.AuthorDTO;
import com.example.libraryOneToMany.DTO.BookDTO;
import com.example.libraryOneToMany.DTO.BookWithAuthorDTO;
import com.example.libraryOneToMany.DTO.CreateBookDTO;
import com.example.libraryOneToMany.entity.Author;
import com.example.libraryOneToMany.entity.Book;
import com.example.libraryOneToMany.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    // GET  /books
    @GetMapping()
    public List<BookWithAuthorDTO> findAll() {
        return bookService.findAll();
    }

    // GET  /books/{id}
    @GetMapping("/{id}")
    public BookDTO getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    //  POST  /books
    @PostMapping()
    public ResponseEntity<Book> createBook(@Valid @RequestBody CreateBookDTO dto) {
        return ResponseEntity.status(201).body(bookService.createBook(dto));
    }

    //  DELETE  /books/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok().body("deleted successfully");
    }

    //  UPDATE   /books/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable int id,@Valid @RequestBody CreateBookDTO dto) {
        return ResponseEntity.status(201).body(bookService.updateBook(id, dto));
    }

    // GET /books/search?title=Harry
    @GetMapping("/search")
    public List<BookDTO> searchBooksByTitle(@RequestParam String title) {
        return bookService.searchBooksByTitle(title);
    }

    // GET /books/category/{category}
    @GetMapping("/category/{category}")
    public List<BookDTO> getBooksByCategory(@PathVariable String category) {
        return bookService.getBooksByCategory(category);
    }

    // GET /books/price?min=100000
    @GetMapping("/price")
    public List<BookDTO> getBooksByPrice(@RequestParam double min) {
        return bookService.getBooksByPrice(min);
    }
}
