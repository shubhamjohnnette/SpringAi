package com.resuming.identity_service.service;

import com.resuming.identity_service.entity.User;
import com.resuming.identity_service.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepo repository;

    public UserService(UserRepo repository) {
        this.repository = repository;
    }

    // Create
    public User save(User user) {
        return repository.save(user);
    }

    // Read all
    public List<User> getAll() {
        return repository.findAll();
    }

    // Read by ID
    public User getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Update
    public User update(int id, User user) {
        User existing = getById(id);

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());

        return repository.save(existing);
    }

    // Delete
    public void delete(int id) {
        repository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmailIgnoreCase(email);
    }
}