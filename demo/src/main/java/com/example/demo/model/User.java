package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public User(){}

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    //Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

/*
Annotations explained

@Entity — marks class as JPA entity (Hibernate maps it).

@Table(name="users") — explicit DB table name.

@Id — primary key.

@GeneratedValue(strategy = GenerationType.IDENTITY) — DB generates PK (auto-increment). Works well with MySQL AUTO_INCREMENT.

@Column(unique=true) — adds a unique constraint on email.

Why chosen

Simple POJO that maps directly to DB.

IDENTITY avoids Hibernate sequence complications – standard for MySQL.

Things to consider

Validation: annotate fields with @NotNull, @Email in DTO or entity if desired.

DTOs: in real apps, avoid exposing JPA entities directly in controllers — use DTOs to decouple API model from persistence model.

Lazy loading: relationships default to EAGER or LAZY depending on mapping; watch N+1 queries.
 */
