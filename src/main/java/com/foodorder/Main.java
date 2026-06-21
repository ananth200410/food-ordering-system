// ── Main.java ─────────────────────────────────────────────
package com.foodorder;

import com.foodorder.config.DBConnection;
import com.foodorder.ui.MainMenu;

public class Main {
    public static void main(String[] args) {
        // Verify DB connection on startup
        try {
            DBConnection.getConnection();
            System.out.println("✔ Database connected successfully.");
        } catch (Exception e) {
            System.err.println("✘ Database connection failed: " + e.getMessage());
            System.err.println("Check MySQL is running and credentials in DBConnection.java");
            return;
        }

        new MainMenu().start();
        DBConnection.closeConnection();
    }
}
