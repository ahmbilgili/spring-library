package com.ahmbilgili.library.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.AssertFalse;

@Entity

public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String releaseDate;

    @ManyToOne(optional = false)
    @JoinColumn(name="author_id")
    private Author author;

    @Column(nullable = false)
    private int totalCopies;

    @Column(nullable = false)
    private int availableCopies;

    // When Hibernate loads a row from DB
    // It first creates an empty object
    // Then it fills in the fields

    protected Book() {};

    public Book(String name, String releaseDate, int totalCopies, Author author) {
        this.name = name;
        this.releaseDate = releaseDate;
        this.availableCopies = totalCopies;
        this.totalCopies = totalCopies;
        this.author = author;
    }
    public long getId() { return id; }
    public String getName() { return name; }
    public String getReleaseDate() { return releaseDate; }
    public String getAuthor() { return author.getName(); }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public void setName(String name) { this.name = name; }
    public void setReleaseDate(String date) { this.releaseDate = date; }
    public void setAuthor(Author author) { this.author = author; }
}
