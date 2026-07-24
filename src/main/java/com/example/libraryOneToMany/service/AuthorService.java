package com.example.libraryOneToMany.service;

import com.example.libraryOneToMany.DTO.AuthorDTO;
import com.example.libraryOneToMany.DTO.BookDTO;
import com.example.libraryOneToMany.DTO.CreateAuthorDTO;
import com.example.libraryOneToMany.entity.Author;
import com.example.libraryOneToMany.entity.Book;
import com.example.libraryOneToMany.repository.AuthorRepo;
import com.example.libraryOneToMany.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    @Autowired
    protected AuthorRepo authorRepo;
    @Autowired
    protected BookRepo bookRepo;

    // GET /authors
    public List<AuthorDTO> getAllAuthors(){
        List<Author> authors = authorRepo.findAll();
        List<AuthorDTO> authorDTOS = new ArrayList<>();
        for (Author author : authors){
            AuthorDTO authorDTO = new AuthorDTO();
            authorDTO.setAuthorId(author.getId());
            authorDTO.setFullName(author.getFullName());
            authorDTO.setEmail(author.getEmail());
            authorDTO.setPhone(author.getPhone());
            authorDTO.setNationality(author.getNationality());
            authorDTO.setBirthYear(author.getBirthYear());
            authorDTOS.add(authorDTO);
        }
        return authorDTOS;
    }

    // GET  /authors/{id}
    public AuthorDTO getAuthorById(int id) {
        Author author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));

        AuthorDTO authorDTO = new AuthorDTO();
        authorDTO.setAuthorId(author.getId());
        authorDTO.setFullName(author.getFullName());
        authorDTO.setEmail(author.getEmail());
        authorDTO.setPhone(author.getPhone());
        authorDTO.setNationality(author.getNationality());
        authorDTO.setBirthYear(author.getBirthYear());
        return authorDTO;
    }

    // GET /authors/{id}/books
    public List<BookDTO> getAllBooksEachAuthor(int id){
        List<Book> books = bookRepo.findByAuthorId(id);
        List<BookDTO> bookDTOS = new ArrayList<>();
        for (Book book : books){
            BookDTO bookDTO = new BookDTO();

            bookDTO.setBookId(book.getId());
            bookDTO.setTitle(book.getTitle());
            bookDTO.setCategory(book.getCategory());
            bookDTO.setPrice(book.getPrice());
            bookDTO.setPublishYear(book.getPublishYear());
            bookDTO.setQuantity(book.getQuantity());
            bookDTO.setAuthorName(book.getAuthor().getFullName());
            bookDTOS.add(bookDTO);
        }
        return bookDTOS;
    }

    // POST  /authors
    public Author CreateAuthor(CreateAuthorDTO dto){
        Author author = new Author();
        author.setFullName(dto.getFullName());
        author.setEmail(dto.getEmail());
        author.setPhone(dto.getPhone());
        author.setNationality(dto.getNationality());
        author.setBirthYear(dto.getBirthYear());
        authorRepo.save(author);
        return author;
    }

    // DELETE  /authors/{id}
    public Author deleteAuthor(int id){
        Author author = authorRepo.findById(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        authorRepo.delete(author);
        return author;
    }

    // PUT  /authors/{id}
    public Author updateAuthor(int id, CreateAuthorDTO dto){
        Author author = authorRepo.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NOT FOUND"
        ));
        author.setFullName(dto.getFullName());
        author.setEmail(dto.getEmail());
        author.setPhone(dto.getPhone());
        author.setNationality(dto.getNationality());
        author.setBirthYear(dto.getBirthYear());

        return authorRepo.save(author);
    }
}
