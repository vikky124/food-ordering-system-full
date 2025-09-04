package com.example.foodorder.service;

import com.example.foodorder.dto.CreateUserRequest;
import com.example.foodorder.model.User;

import java.util.List;

public interface UserService {
    User createUser(CreateUserRequest req);
    User getById(String userId);
    List<User> getAllUsers();
}
