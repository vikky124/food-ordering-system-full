package com.example.foodorder.repository;

import com.example.foodorder.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private final Map<String, User> store = new ConcurrentHashMap<>();

    public User save(User u) { store.put(u.getId(), u); return u; }
    public Optional<User> findById(String id) { return Optional.ofNullable(store.get(id)); }
    public Optional<User> findByName(String name) { return store.values().stream().filter(u -> u.getName().equalsIgnoreCase(name)).findFirst(); }
    public List<User> findAll() { return new ArrayList<>(store.values()); }
}
