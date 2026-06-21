// ── BillDAO.java ──────────────────────────────────────────
package com.foodorder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.foodorder.config.DBConnection;
import com.foodorder.model.Bill;

public class BillDAO {

    public int saveBill(Bill bill) throws SQLException {
        String sql = "INSERT INTO bills (order_id, subtotal, tax_amount, discount, "
                   + "grand_total, file_path) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, bill.getOrderId());
            ps.setDouble(2, bill.getSubtotal());
            ps.setDouble(3, bill.getTaxAmount());
            ps.setDouble(4, bill.getDiscount());
            ps.setDouble(5, bill.getGrandTotal());
            ps.setString(6, bill.getFilePath());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                bill.setBillId(id);
                return id;
            }
        }
        return -1;
    }

    public Bill getBillByOrderId(int orderId) throws SQLException {
        String sql = "SELECT * FROM bills WHERE order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        }
        return null;
    }

    private Bill mapRow(ResultSet rs) throws SQLException {
        Bill b = new Bill();
        b.setBillId(rs.getInt("bill_id"));
        b.setOrderId(rs.getInt("order_id"));
        b.setSubtotal(rs.getDouble("subtotal"));
        b.setTaxAmount(rs.getDouble("tax_amount"));
        b.setDiscount(rs.getDouble("discount"));
        b.setGrandTotal(rs.getDouble("grand_total"));
        b.setBillDate(rs.getTimestamp("bill_date"));
        b.setFilePath(rs.getString("file_path"));
        return b;
    }
}
