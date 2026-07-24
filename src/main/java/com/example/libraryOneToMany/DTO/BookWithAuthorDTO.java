package com.example.libraryOneToMany.DTO;

import java.math.BigDecimal;

public class BookWithAuthorDTO {
    private int bookId;
    private String title;
    private String category;
    private BigDecimal price;
    private int publishYear;
    private int quantity;
    private String authorName;

    public BookWithAuthorDTO() {
    }

    public BookWithAuthorDTO(int bookId, String title, String category, BigDecimal price, int publishYear, int quantity, String authorName) {
        this.bookId = bookId;
        this.title = title;
        this.category = category;
        this.price = price;
        this.publishYear = publishYear;
        this.quantity = quantity;
        this.authorName = authorName;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
}
