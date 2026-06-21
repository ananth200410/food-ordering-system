// ── MainMenu.java ─────────────────────────────────────────
package com.foodorder.ui;

import java.util.Scanner;

import com.foodorder.model.User;
import com.foodorder.service.AuthService;

public class MainMenu {

    private final Scanner     sc          = new Scanner(System.in);
    private final AuthService authService = new AuthService();

    public void start() {
        printBanner();
        while (true) {
            System.out.println("\n" + "═".repeat(40));
            System.out.println("      ONLINE FOOD ORDERING SYSTEM");
            System.out.println("═".repeat(40));
            System.out.println(" 1. Login");
            System.out.println(" 2. Register");
            System.out.println(" 0. Exit");
            System.out.print("\nChoose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> handleLogin();
                case "2" -> handleRegister();
                case "0" -> {
                    System.out.println("Thank you! Goodbye.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void handleLogin() {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        User user = authService.login(username, password);
        if (user == null) return;

        if ("ADMIN".equals(user.getRole())) {
            new AdminPanel(user, sc).show();
        } else {
            new CustomerPanel(user, sc).show();
        }
    }

    private void handleRegister() {
        System.out.println("\n--- New Customer Registration ---");
        System.out.print("Full Name  : "); String name  = sc.nextLine().trim();
        System.out.print("Username   : "); String uname = sc.nextLine().trim();
        System.out.print("Password   : "); String pass  = sc.nextLine().trim();
        System.out.print("Email      : "); String email = sc.nextLine().trim();
        System.out.print("Phone      : "); String phone = sc.nextLine().trim();

        authService.register(uname, pass, name, email, phone);
    }

    private void printBanner() {
        System.out.println("""
                ╔══════════════════════════════════════════════╗
                ║       ONLINE FOOD ORDERING SYSTEM v1.0       ║
                ║          Powered by Java + MySQL             ║
                ╚══════════════════════════════════════════════╝
                """);
    }
}
