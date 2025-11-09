package com.example.demo.Services;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private List<Map<String, Object>> users = new ArrayList<>();

    public UserService() {
        loadDummyUsers();
    }

    // Load dummy users
    private void loadDummyUsers() {
        users.add(createUser(1, "alice", "alice@example.com"));
        users.add(createUser(2, "bob", "bob@example.com"));
    }

    private Map<String, Object> createUser(int id, String username, String email) {
        Map<String, Object> user = new HashMap<>();
        user.put("id", id);
        user.put("username", username);
        user.put("email", email);
        return user;
    }

    // Get all users
    public List<Map<String, Object>> getAllUsers() {
        return users;
    }

    // Get user by username
    public Map<String, Object> getUserByUsername(String username) {
        for (Map<String, Object> user : users) {
            String uname = (String) user.get("username");
            if (uname != null && uname.equalsIgnoreCase(username)) {
                return user;
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User not found: " + username);
        return response;
    }

    // ✅ Register new user (return message instead of exception)
    public Map<String, Object> registerUser(Map<String, Object> user) {
        String username = (String) user.get("username");
        String email = (String) user.get("email");

        // If username is missing → return message instead of throwing error
        if (username == null || username.isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Username is required");
            return response;
        }

        // Check if username already exists
        for (Map<String, Object> existingUser : users) {
            String uname = (String) existingUser.get("username");
            if (uname != null && uname.equalsIgnoreCase(username)) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Username already exists");
                return response;
            }
        }

        int nextId = users.size() + 1;
        user.put("id", nextId);
        users.add(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfuclearlly");
        response.put("user", user);
        return response;
    }
}
