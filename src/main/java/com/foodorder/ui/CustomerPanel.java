// ── CustomerPanel.java ────────────────────────────────────
package com.foodorder.ui;

import java.util.List;
import java.util.Scanner;

import com.foodorder.model.Bill;
import com.foodorder.model.MenuItem;
import com.foodorder.model.Order;
import com.foodorder.model.OrderItem;
import com.foodorder.model.User;
import com.foodorder.service.BillService;
import com.foodorder.service.MenuService;
import com.foodorder.service.OrderService;

public class CustomerPanel {

    private final User         customer;
    private final Scanner      sc;
    private final MenuService  menuService  = new MenuService();
    private final OrderService orderService = new OrderService();
    private final BillService  billService  = new BillService();

    public CustomerPanel(User customer, Scanner sc) {
        this.customer = customer;
        this.sc       = sc;
    }

    public void show() {
        while (true) {
            System.out.println("\n" + "═".repeat(45));
            System.out.println("     CUSTOMER PANEL — " + customer.getFullName());
            System.out.println("═".repeat(45));
            System.out.println(" 1. Browse Menu");
            System.out.println(" 2. Place New Order");
            System.out.println(" 3. View My Orders");
            System.out.println(" 4. Track Order Status");
            System.out.println(" 5. View / Reprint Bill");
            System.out.println(" 0. Logout");
            System.out.print("\nChoose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> browseMenu();
                case "2" -> placeOrder();
                case "3" -> viewMyOrders();
                case "4" -> trackOrder();
                case "5" -> reprintBill();
                case "0" -> { System.out.println("Logged out. Goodbye!"); return; }
                default  -> System.out.println("Invalid option.");
            }
        }
    }

    private void browseMenu() {
        List<MenuItem> items = menuService.getAvailableMenu();
        menuService.printMenu(items);
    }

    private void placeOrder() {
        List<MenuItem> availableItems = menuService.getAvailableMenu();
        if (availableItems.isEmpty()) {
            System.out.println("No items available right now.");
            return;
        }

        // Create the order record
        Order order = orderService.createOrder(customer.getUserId());
        if (order == null) { System.out.println("Failed to create order."); return; }

        System.out.println("\n🛒  Order #" + order.getOrderId() + " started.");
        menuService.printMenu(availableItems);

        boolean ordering = true;
        while (ordering) {
            System.out.println("\n a) Add item   c) Checkout   x) Cancel");
            System.out.print("Choice: ");
            String cmd = sc.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "a" -> {
                    System.out.print("Item ID: ");
                    try {
                        int itemId = Integer.parseInt(sc.nextLine().trim());
                        MenuItem selected = menuService.getItemById(itemId);
                        if (selected == null || !selected.isAvailable()) {
                            System.out.println("Item not available.");
                            break;
                        }
                        System.out.print("Quantity: ");
                        int qty = Integer.parseInt(sc.nextLine().trim());
                        if (qty < 1) { System.out.println("Quantity must be ≥ 1."); break; }

                        boolean added = orderService.addItemToOrder(order, selected, qty);
                        if (added) {
                            System.out.printf("✔ Added: %s x%d = ₹%.2f%n",
                                    selected.getName(), qty, selected.getPrice() * qty);
                            System.out.printf("   Cart total: ₹%.2f%n", order.getTotalAmount());
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input.");
                    }
                }
                case "c" -> {
                    if (order.getItems().isEmpty()) {
                        System.out.println("Cart is empty. Add items first.");
                        break;
                    }
                    orderService.updateStatus(order.getOrderId(), "CONFIRMED");
                    order.setStatus("CONFIRMED");
                    Bill bill = billService.generateBill(
                            order, order.getItems(), customer.getFullName());
                    System.out.println("🎉 Order placed successfully!");
                    ordering = false;
                }
                case "x" -> {
                    orderService.updateStatus(order.getOrderId(), "CANCELLED");
                    System.out.println("✘ Order cancelled.");
                    ordering = false;
                }
                default -> System.out.println("Invalid.");
            }
        }
    }

    private void viewMyOrders() {
        List<Order> orders = orderService.getUserOrders(customer.getUserId());
        if (orders.isEmpty()) { System.out.println("No orders yet."); return; }

        System.out.println("\n" + "=".repeat(65));
        System.out.printf("%-8s %-20s %-12s %-10s%n", "OrderID", "Date", "Status", "Total");
        System.out.println("-".repeat(65));
        for (Order o : orders) {
            System.out.printf("%-8d %-20s %-12s ₹%-10.2f%n",
                    o.getOrderId(),
                    o.getOrderDate().toString().substring(0, 19),
                    o.getStatus(), o.getTotalAmount());
        }
        System.out.println("=".repeat(65));
    }

    private void trackOrder() {
        System.out.print("\nEnter Order ID to track: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Order order = orderService.getOrder(id);
            if (order == null || order.getUserId() != customer.getUserId()) {
                System.out.println("Order not found.");
                return;
            }
            System.out.printf("%n📦 Order #%d Status: [ %s ]%n", id, order.getStatus());
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }

    private void reprintBill() {
        System.out.print("\nEnter Order ID for bill: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Order order = orderService.getOrder(id);
            if (order == null || order.getUserId() != customer.getUserId()) {
                System.out.println("Order not found."); return;
            }
            List<OrderItem> items = orderService.getOrderItems(id);
            Bill bill = new Bill(order.getOrderId(),
                    order.getTotalAmount(),
                    order.getTotalAmount() * 0.05,
                    0,
                    order.getTotalAmount() * 1.05);
            billService.printBill(order, items, customer.getFullName(), bill);
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }
}

