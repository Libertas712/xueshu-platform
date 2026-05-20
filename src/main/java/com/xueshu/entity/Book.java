package com.xueshu.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seller_id", nullable = false)
    private Long sellerId;

    @Column(length = 200, nullable = false)
    private String title;

    @Column(length = 100)
    private String author;

    @Column(length = 100)
    private String publisher;

    @Column(length = 50)
    private String isbn;

    @Column(length = 100)
    private String category;

    @Column(length = 100)
    private String major;

    @Column(length = 50)
    private String grade;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 500)
    private String coverImage;

    @Column(columnDefinition = "text")
    private String images;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @Column(name = "book_condition", length = 20)
    private String condition;

    @Column(columnDefinition = "tinyint default 0")
    private Integer hasNotes = 0;

    @Column(columnDefinition = "tinyint default 0")
    private Integer isFree = 0;

    @Column(columnDefinition = "int default 0")
    private Integer viewCount = 0;

    @Column(columnDefinition = "tinyint default 1")
    private Integer status = 1;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
