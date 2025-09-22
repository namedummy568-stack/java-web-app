package com.example;

import java.util.HashMap;
import java.util.Map;

public class UserService {

    private Map<String, User> users = new HashMap<>();

    public UserService() {
        // Initialize with some dummy users
        users.put("admin", new User("admin", "admin123", "Administrator", 1));
        users.put("user1", new User("user1", "pass123", "John Doe", 2));
    }

    public User authenticate(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("User " + username + " authenticated successfully.");
            return user;
        }
        System.out.println("Authentication failed for user " + username + ".");
        return null;
    }

    public boolean registerUser(String username, String password, String fullName, String roleIdStr) {
        if (users.containsKey(username)) {
            System.out.println("Username " + username + " already exists.");
            return false;
        }
        if (roleIdStr == null || roleIdStr.trim().isEmpty()) {
            System.err.println("Role ID cannot be null or empty.");
            return false;
        }
        try {
            // Data conversion from String to int
            int roleId = Integer.parseInt(roleIdStr);
            User newUser = new User(username, password, fullName, roleId);
            users.put(username, newUser);
            System.out.println("User " + username + " registered successfully.");
            return true;
        } catch (NumberFormatException e) {
            System.err.println("Invalid role ID format: " + roleIdStr);
            return false;
        }
    }

    public User getUserById(Object id) {
        if (id instanceof Integer) {
            // Type casting from Object to Integer
            Integer userId = (Integer) id;
            for (User user : users.values()) {
                if (user.getId() == userId) {
                    return user;
                }
            }
        } else if (id instanceof String) {
            // Data conversion from String to int for lookup
            try {
                Integer userId = Integer.parseInt((String) id);
                for (User user : users.values()) {
                    if (user.getId() == userId) {
                        return user;
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid user ID format (String): " + id + ". Must be a valid integer.");
                return null; // Return null for invalid ID format
            }
        }
        return null;
    }

    // Inner User class for demonstration
    private static class User {
        private String username;
        private String password;
        private String fullName;
        private int id; // Represents role ID or unique user ID

        public User(String username, String password, String fullName, int id) {
            this.username = username;
            this.password = password;
            this.fullName = fullName;
            this.id = id;
        }

        public String getUsername() {
            return username;
        }

        public String getPassword() {
            return password;
        }

        public String getFullName() {
            return fullName;
        }

        public int getId() {
            return id;
        }
    }
}