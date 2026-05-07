package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);
}

/*
What it provides

CRUD methods out-of-the-box (save, findAll, findById, delete, etc.).

Query derivation by method name (e.g., findByEmail(String email)).

Paging & sorting support.

Why use Spring Data JPA

Saves boilerplate DAO code.

Integrates with Spring transactions and entity manager nicely.
 */