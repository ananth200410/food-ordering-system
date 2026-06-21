// ── User.java ────────────────────────────────────────────
package com.foodorder.model;

public class User {
    private int    userId;
    private String username;
    private String password;
    private String role;       // "ADMIN" or "CUSTOMER"
    private String fullName;
    private String email;
    private String phone;

    public User() {}

    public User(String username, String password, String role,
                String fullName, String email, String phone) {
        this.username = username;
        this.password = password;
        this.role     = role;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
    }

    // Getters & Setters
    public int    getUserId()   { return userId;   }
    public void   setUserId(int userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void   setUsername(String u) { this.username = u; }
    public String getPassword() { return password; }
    public void   setPassword(String p) { this.password = p; }
    public String getRole()     { return role;     }
    public void   setRole(String r) { this.role = r; }
    public String getFullName() { return fullName; }
    public void   setFullName(String f) { this.fullName = f; }
    public String getEmail()    { return email;    }
    public void   setEmail(String e) { this.email = e; }
    public String getPhone()    { return phone;    }
    public void   setPhone(String p) { this.phone = p; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s) — %s", userId, fullName, username, role);
    }
}
