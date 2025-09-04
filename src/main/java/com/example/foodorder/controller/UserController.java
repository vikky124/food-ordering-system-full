package com.example.foodorder.controller;

import com.example.foodorder.dto.CreateUserRequest;
import com.example.foodorder.model.User;
import com.example.foodorder.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody CreateUserRequest req) {
        return ResponseEntity.ok(service.createUser(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable String id) { return ResponseEntity.ok(service.getById(id)); }


    @GetMapping("/userDtails")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }

}
