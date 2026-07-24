package com.example.libraryOneToMany.service;

import com.example.libraryOneToMany.DTO.AuthorDTO;
import com.example.libraryOneToMany.DTO.BookDTO;
import com.example.libraryOneToMany.DTO.BookWithAuthorDTO;
import com.example.libraryOneToMany.DTO.CreateBookDTO;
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
public class BookService {
    @Autowired
    private BookRepo bookRepo;
    @Autowired
    protected AuthorRepo authorRepo;

    // GET /books
    public List<BookWithAuthorDTO> findAll() {
        List<Book> books = bookRepo.findAll();
        List<BookWithAuthorDTO> bookWithAuthorDTOs = new ArrayList<>();
        for (Book book : books) {
            BookWithAuthorDTO bookWithAuthorDTO = new BookWithAuthorDTO();
            bookWithAuthorDTO.setBookId(book.getId());
            bookWithAuthorDTO.setTitle(book.getTitle());
            bookWithAuthorDTO.setCategory(book.getCategory());
            bookWithAuthorDTO.setPrice(book.getPrice());
            bookWithAuthorDTO.setPublishYear(book.getPublishYear());
            bookWithAuthorDTO.setQuantity(book.getQuantity());
            bookWithAuthorDTO.setAuthorName(book.getAuthor().getFullName());
            bookWithAuthorDTOs.add(bookWithAuthorDTO);
        }

        return bookWithAuthorDTOs;
    }

    // GET  /books/{id}
    public BookDTO getBookById(int id) {
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        BookDTO bookDTO = new BookDTO();
        bookDTO.setBookId(book.getId());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setCategory(book.getCategory());
        bookDTO.setPrice(book.getPrice());
        bookDTO.setPublishYear(book.getPublishYear());
        bookDTO.setQuantity(book.getQuantity());
        bookDTO.setAuthorName(book.getAuthor().getFullName());
        return bookDTO;
    }

    //  POST  /books
    public Book createBook(CreateBookDTO dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setCategory(dto.getCategory());
        book.setPrice(dto.getPrice());
        book.setPublishYear(dto.getPublishYear());
        book.setQuantity(dto.getQuantity());
        //  Tìm author dựa vào id
        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author Not Found"));
        book.setAuthor(author);

        return bookRepo.save(book);
    }

    //    delete   DELETE  /books/{id}
    public void deleteBook(int id) {
        bookRepo.deleteById(id);
    }

    //    update   PUT  /books/{id}
    public Book updateBook( int id, CreateBookDTO dto) {
        // Tìm book cần update dựa vào id
        Book book = bookRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book Not Found"));
        book.setTitle(dto.getTitle());
        book.setCategory(dto.getCategory());
        book.setPrice(dto.getPrice());
        book.setPublishYear(dto.getPublishYear());
        book.setQuantity(dto.getQuantity());
//       tìm author ứng với id trong dto
        Author author = authorRepo.findById(dto.getAuthorId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author Not Found"));
        book.setAuthor(author);

        return bookRepo.save(book);
    }

    // GET /books/search?title=...
    public List<BookDTO> searchBooksByTitle(String title) {
        List<Book> books = bookRepo.findByTitleContainingIgnoreCase(title);

        List<BookDTO> bookDTOS = new ArrayList<>();

        for (Book book : books) {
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

    // GET /books/category/{category}
    public List<BookDTO> getBooksByCategory(String category) {
        List<Book> books = bookRepo.findByCategoryIgnoreCase(category);

        List<BookDTO> bookDTOS = new ArrayList<>();

        for (Book book : books) {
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

    // GET /books/price?min=100000
    public List<BookDTO> getBooksByPrice(double min) {
        List<Book> books = bookRepo.findByPriceGreaterThan(min);

        List<BookDTO> bookDTOS = new ArrayList<>();

        for (Book book : books) {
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
}
