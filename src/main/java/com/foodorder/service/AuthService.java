// ── AuthService.java ──────────────────────────────────────
package com.foodorder.service;

import java.sql.SQLException;

import com.foodorder.dao.UserDAO;
import com.foodorder.model.User;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        try {
            User user = userDAO.authenticate(username, password);
            if (user != null) {
                System.out.println("\n✔  Welcome, " + user.getFullName() + "! [" + user.getRole() + "]");
            } else {
                System.out.println("\n✘  Invalid username or password.");
            }
            return user;
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
            return null;
        }
    }

    public boolean register(String username, String password, String fullName,
                            String email, String phone) {
        try {
            if (userDAO.usernameExists(username)) {
                System.out.println("✘  Username already taken. Try another.");
                return false;
            }
            User user = new User(username, password, "CUSTOMER", fullName, email, phone);
            boolean ok = userDAO.registerUser(user);
            if (ok) System.out.println("✔  Registration successful! You can now log in.");
            return ok;
        } catch (SQLException e) {
            System.err.println("Registration error: " + e.getMessage());
            return false;
        }
    }
}
