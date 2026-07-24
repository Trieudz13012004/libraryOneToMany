package com.example.libraryOneToMany.repository;

import com.example.libraryOneToMany.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {

    // GET /authors/{id}/books
    List<Book> findByAuthorId(int id);

    // GET /books/search?title=Harry
    List<Book> findByTitleContainingIgnoreCase(String title);

    // GET /books/category/{category}
    List<Book> findByCategoryIgnoreCase(String category);

    // GET /books/price?min=100000
    List<Book> findByPriceGreaterThan(double min);

}
