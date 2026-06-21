// ── MenuDAO.java ──────────────────────────────────────────
package com.foodorder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodorder.config.DBConnection;
import com.foodorder.model.MenuItem;

public class MenuDAO {

    public List<MenuItem> getAllItems() throws SQLException {
        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT m.*, c.category_name FROM menu_items m "
                   + "JOIN categories c ON m.category_id = c.category_id "
                   + "ORDER BY c.category_name, m.name";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public List<MenuItem> getAvailableItems() throws SQLException {
        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT m.*, c.category_name FROM menu_items m "
                   + "JOIN categories c ON m.category_id = c.category_id "
                   + "WHERE m.available = 1 ORDER BY c.category_name, m.name";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public MenuItem getItemById(int itemId) throws SQLException {
        String sql = "SELECT m.*, c.category_name FROM menu_items m "
                   + "JOIN categories c ON m.category_id = c.category_id "
                   + "WHERE m.item_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        }
        return null;
    }

    public boolean addItem(MenuItem item) throws SQLException {
        String sql = "INSERT INTO menu_items (name, description, price, category_id, available) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setInt(4, item.getCategoryId());
            ps.setBoolean(5, item.isAvailable());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateItem(MenuItem item) throws SQLException {
        String sql = "UPDATE menu_items SET name=?, description=?, price=?, "
                   + "category_id=?, available=? WHERE item_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setInt(4, item.getCategoryId());
            ps.setBoolean(5, item.isAvailable());
            ps.setInt(6, item.getItemId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteItem(int itemId) throws SQLException {
        String sql = "DELETE FROM menu_items WHERE item_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean toggleAvailability(int itemId) throws SQLException {
        String sql = "UPDATE menu_items SET available = NOT available WHERE item_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> getAllCategories() throws SQLException {
        List<String> cats = new ArrayList<>();
        String sql = "SELECT * FROM categories ORDER BY category_name";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                cats.add(rs.getInt("category_id") + ". " + rs.getString("category_name"));
        }
        return cats;
    }

    private MenuItem mapRow(ResultSet rs) throws SQLException {
        MenuItem m = new MenuItem();
        m.setItemId(rs.getInt("item_id"));
        m.setName(rs.getString("name"));
        m.setDescription(rs.getString("description"));
        m.setPrice(rs.getDouble("price"));
        m.setCategoryId(rs.getInt("category_id"));
        m.setCategoryName(rs.getString("category_name"));
        m.setAvailable(rs.getBoolean("available"));
        return m;
    }
}
