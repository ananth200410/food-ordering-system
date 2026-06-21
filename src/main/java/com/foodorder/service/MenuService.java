// ── MenuService.java ──────────────────────────────────────
package com.foodorder.service;

import java.sql.SQLException;
import java.util.List;

import com.foodorder.dao.MenuDAO;
import com.foodorder.model.MenuItem;

public class MenuService {
    private final MenuDAO menuDAO = new MenuDAO();

    public List<MenuItem> getAvailableMenu() {
        try { return menuDAO.getAvailableItems(); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }

    public List<MenuItem> getAllMenuItems() {
        try { return menuDAO.getAllItems(); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }

    public MenuItem getItemById(int id) {
        try { return menuDAO.getItemById(id); }
        catch (SQLException e) { System.err.println(e.getMessage()); return null; }
    }

    public boolean addItem(MenuItem item) {
        try { return menuDAO.addItem(item); }
        catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public boolean updateItem(MenuItem item) {
        try { return menuDAO.updateItem(item); }
        catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public boolean deleteItem(int id) {
        try { return menuDAO.deleteItem(id); }
        catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public boolean toggleAvailability(int id) {
        try { return menuDAO.toggleAvailability(id); }
        catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public List<String> getCategories() {
        try { return menuDAO.getAllCategories(); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }

    public void printMenu(List<MenuItem> items) {
        System.out.println("\n" + "=".repeat(75));
        System.out.printf("%-4s %-30s %-20s %-10s %s%n",
                "ID", "Name", "Category", "Price", "Status");
        System.out.println("-".repeat(75));
        String lastCat = "";
        for (MenuItem m : items) {
            if (!m.getCategoryName().equals(lastCat)) {
                System.out.println("\n  *** " + m.getCategoryName() + " ***");
                lastCat = m.getCategoryName();
            }
            System.out.println(m);
        }
        System.out.println("=".repeat(75));
    }
}
