package com.example.foodorder.service.impl;

import com.example.foodorder.dto.CreateUserRequest;
import com.example.foodorder.model.User;
import com.example.foodorder.repository.UserRepository;
import com.example.foodorder.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    public UserServiceImpl(UserRepository repo) { this.repo = repo; }

    @Override
    public User createUser(CreateUserRequest req) {
        if (req == null || req.name == null || req.name.isBlank()) throw new IllegalArgumentException("User name required");
        User u = new User(req.name);
        return repo.save(u);
    }

    @Override
    public User getById(String userId) {
        return repo.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}
