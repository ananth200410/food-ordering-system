// ── OrderService.java ─────────────────────────────────────
package com.foodorder.service;

import java.sql.SQLException;
import java.util.List;

import com.foodorder.dao.OrderDAO;
import com.foodorder.model.MenuItem;
import com.foodorder.model.Order;
import com.foodorder.model.OrderItem;

public class OrderService {
    private final OrderDAO orderDAO = new OrderDAO();

    public Order createOrder(int userId) {
        try {
            Order order = new Order(userId);
            int id = orderDAO.createOrder(order);
            if (id > 0) return order;
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return null;
    }

    public boolean addItemToOrder(Order order, MenuItem item, int qty) {
        try {
            OrderItem oi = new OrderItem(item.getItemId(), item.getName(), qty, item.getPrice());
            oi.setOrderId(order.getOrderId());
            boolean ok = orderDAO.addOrderItem(oi);
            if (ok) {
                order.addItem(oi);
                double newTotal = order.getTotalAmount() + oi.getSubtotal();
                order.setTotalAmount(newTotal);
                orderDAO.updateOrderTotal(order.getOrderId(), newTotal);
            }
            return ok;
        } catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public boolean updateStatus(int orderId, String status) {
        try { return orderDAO.updateOrderStatus(orderId, status); }
        catch (SQLException e) { System.err.println(e.getMessage()); return false; }
    }

    public List<Order> getUserOrders(int userId) {
        try { return orderDAO.getOrdersByUser(userId); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }

    public List<Order> getAllOrders() {
        try { return orderDAO.getAllOrders(); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }

    public Order getOrder(int orderId) {
        try { return orderDAO.getOrderById(orderId); }
        catch (SQLException e) { System.err.println(e.getMessage()); return null; }
    }

    public List<OrderItem> getOrderItems(int orderId) {
        try { return orderDAO.getOrderItems(orderId); }
        catch (SQLException e) { System.err.println(e.getMessage()); return List.of(); }
    }
}
