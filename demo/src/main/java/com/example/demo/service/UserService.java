package com.example.demo.service;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.exception.EmailAlreadyExistsException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;   // <-- Spring injects repository bean here
    }

    // CREATE USER
    public UserResponseDTO saveUser(UserRequestDTO dto) {
        if (repo.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists: " + dto.getEmail());
        }

        // Convert DTO → Entity
        User user = new User(dto.getName(), dto.getEmail());

        // Save to DB
        User saved = repo.save(user);

        // Convert Entity → Response DTO
        return new UserResponseDTO(saved.getId(), saved.getName(), saved.getEmail());
    }

    // GET USER BY ID
    @Cacheable(value = "users", key = "#id")
    public UserResponseDTO getUserById(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
        System.out.println("Fetching user from DB...");

        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail());
    }

    // GET ALL USERS
    public List<UserResponseDTO> getAllUsers() {
        return repo.findAll()
                .stream()
                .map(user ->
                        new UserResponseDTO(
                                user.getId(),
                                user.getName(),
                                user.getEmail()
                        )
                )
                .toList();
    }

    public long countUsers() {
        return repo.count();
    }
}

/*
Why service layer ?
Encapsulates business logic (validation, transformations, transactions).
Helps testing (unit test service using mocked repo).
Keeps controller thin.

Transaction management:
Repository methods are transactional by default for data operations through Spring Data. If you need multi-step transactions, annotate service methods with @Transactional.
 */
