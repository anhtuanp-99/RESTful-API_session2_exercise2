package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        // Khởi tạo dữ liệu giả lập (3 user)
        users.add(new User(1L, "admin", "admin@example.com", "ADMIN"));
        users.add(new User(2L, "john_doe", "john@example.com", "USER"));
        users.add(new User(3L, "jane_smith", "jane@example.com", "USER"));
    }

    public List<User> findAll() {
         return new ArrayList<>(users);
    }
}
