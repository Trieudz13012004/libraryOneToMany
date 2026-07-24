package com.example.libraryOneToMany.controller;

import com.example.libraryOneToMany.DTO.AuthorDTO;
import com.example.libraryOneToMany.DTO.BookDTO;
import com.example.libraryOneToMany.DTO.CreateAuthorDTO;
import com.example.libraryOneToMany.entity.Author;
import com.example.libraryOneToMany.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    @Autowired
    private AuthorService authorService;

    // GET  /authors
    @GetMapping()
    public List<AuthorDTO> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    // GET  /authors/{id}
    @GetMapping("/{id}")
    public AuthorDTO getAuthorById(@PathVariable int id) {
        return authorService.getAuthorById(id);
    }

    // getAllBooksEachAuthor
    // GET  /authors/{id}/books
    @GetMapping("/{id}/books")
    public List<BookDTO> getAllBooksEachAuthor(@PathVariable int id) {
        return authorService.getAllBooksEachAuthor(id);
    }

    //  POST  /authors
    @PostMapping()
    public ResponseEntity<Author> addAuthor(@Valid @RequestBody CreateAuthorDTO dto){
        return ResponseEntity.status(201).body(authorService.CreateAuthor(dto));
    }

    //  DELETE  /authors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable int id ){
        authorService.deleteAuthor(id);
        return ResponseEntity.status(200).body("Xóa thành công author có id: " + id);
    }

    //  UPDATE  /authors/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable int id, @Valid @RequestBody CreateAuthorDTO dto){
        return ResponseEntity.status(201).body(authorService.updateAuthor(id,dto));
    }
}
