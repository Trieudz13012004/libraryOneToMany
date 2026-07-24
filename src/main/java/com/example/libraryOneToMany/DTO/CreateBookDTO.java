package com.example.libraryOneToMany.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class CreateBookDTO {
    @NotBlank(message = "Chủ đề không được để trống")
    private String title;
    @NotBlank(message = "Loại sách không được để trống")
    private String category;
    @NotNull(message = "Giá không được để trống")
    private BigDecimal price;
    @NotNull(message = "Năm phát hành không được để trống")
    @Positive(message = "Năm phát hành phải lớn hơn 0")
    private int publishYear;
    @NotNull(message = "Số lượng không được để trống")
    @Positive(message = "Số lượng phải lớn hơn 0")
    private int quantity;
    @NotNull(message = "Id tác giả không được để trống")
    @Positive(message = "Id tác giả phải lớn hơn 0")
    private int authorId;

    public CreateBookDTO() {
    }

    public CreateBookDTO(String title, String category, BigDecimal price, int publishYear, int quantity, int authorId) {
        this.title = title;
        this.category = category;
        this.price = price;
        this.publishYear = publishYear;
        this.quantity = quantity;
        this.authorId = authorId;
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

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }
}

