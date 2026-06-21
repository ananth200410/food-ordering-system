// ── AdminPanel.java ───────────────────────────────────────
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

public class AdminPanel {

    private final User         admin;
    private final Scanner      sc;
    private final MenuService  menuService  = new MenuService();
    private final OrderService orderService = new OrderService();
    private final BillService  billService  = new BillService();

    public AdminPanel(User admin, Scanner sc) {
        this.admin = admin;
        this.sc    = sc;
    }

    public void show() {
        while (true) {
            System.out.println("\n" + "═".repeat(45));
            System.out.println("         ADMIN PANEL — " + admin.getFullName());
            System.out.println("═".repeat(45));
            System.out.println(" 1. View Full Menu");
            System.out.println(" 2. Add Menu Item");
            System.out.println(" 3. Update Menu Item");
            System.out.println(" 4. Delete Menu Item");
            System.out.println(" 5. Toggle Item Availability");
            System.out.println(" 6. View All Orders");
            System.out.println(" 7. Update Order Status");
            System.out.println(" 8. View Order Details & Bill");
            System.out.println(" 9. View Order Statistics");
            System.out.println(" 0. Logout");
            System.out.print("\nChoose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> viewMenu();
                case "2" -> addItem();
                case "3" -> updateItem();
                case "4" -> deleteItem();
                case "5" -> toggleAvailability();
                case "6" -> viewAllOrders();
                case "7" -> updateOrderStatus();
                case "8" -> viewOrderDetails();
                case "9" -> viewStatistics();
                case "0" -> { System.out.println("Logged out."); return; }
                default  -> System.out.println("Invalid option.");
            }
        }
    }

    private void viewMenu() {
        List<MenuItem> items = menuService.getAllMenuItems();
        menuService.printMenu(items);
    }

    private void addItem() {
        System.out.println("\n--- Add Menu Item ---");
        menuService.getCategories().forEach(System.out::println);
        System.out.print("Category ID: ");
        int catId;
        try { catId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Invalid ID."); return; }

        System.out.print("Item Name: ");         String name = sc.nextLine().trim();
        System.out.print("Description: ");       String desc = sc.nextLine().trim();
        System.out.print("Price (₹): ");
        double price;
        try { price = Double.parseDouble(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Invalid price."); return; }

        MenuItem item = new MenuItem(name, desc, price, catId, true);
        boolean ok = menuService.addItem(item);
        System.out.println(ok ? "✔ Item added." : "✘ Failed.");
    }

    private void updateItem() {
        System.out.println("\n--- Update Menu Item ---");
        viewMenu();
        System.out.print("Enter Item ID to update: ");
        int id;
        try { id = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Invalid."); return; }

        MenuItem existing = menuService.getItemById(id);
        if (existing == null) { System.out.println("Item not found."); return; }

        System.out.println("Leave blank to keep current value.");
        System.out.print("Name [" + existing.getName() + "]: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = existing.getName();

        System.out.print("Description [" + existing.getDescription() + "]: ");
        String desc = sc.nextLine().trim();
        if (desc.isEmpty()) desc = existing.getDescription();

        System.out.print("Price [" + existing.getPrice() + "]: ");
        String priceStr = sc.nextLine().trim();
        double price = priceStr.isEmpty() ? existing.getPrice() : Double.parseDouble(priceStr);

        existing.setName(name);
        existing.setDescription(desc);
        existing.setPrice(price);

        boolean ok = menuService.updateItem(existing);
        System.out.println(ok ? "✔ Updated." : "✘ Failed.");
    }

    private void deleteItem() {
        System.out.print("\nEnter Item ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            boolean ok = menuService.deleteItem(id);
            System.out.println(ok ? "✔ Deleted." : "✘ Not found.");
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }

    private void toggleAvailability() {
        System.out.print("\nEnter Item ID to toggle availability: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            boolean ok = menuService.toggleAvailability(id);
            System.out.println(ok ? "✔ Availability toggled." : "✘ Failed.");
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }

    private void viewAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) { System.out.println("No orders found."); return; }
        System.out.println("\n" + "=".repeat(70));
        System.out.printf("%-8s %-12s %-20s %-12s %-10s%n",
                "OrderID", "UserID", "Date", "Status", "Total");
        System.out.println("-".repeat(70));
        for (Order o : orders) {
            System.out.printf("%-8d %-12d %-20s %-12s ₹%-10.2f%n",
                    o.getOrderId(), o.getUserId(),
                    o.getOrderDate().toString().substring(0, 19),
                    o.getStatus(), o.getTotalAmount());
        }
        System.out.println("=".repeat(70));
    }

    private void updateOrderStatus() {
        System.out.print("\nEnter Order ID: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.println("Statuses: PENDING / CONFIRMED / PREPARING / DELIVERED / CANCELLED");
            System.out.print("New status: ");
            String status = sc.nextLine().trim().toUpperCase();
            boolean ok = orderService.updateStatus(id, status);
            System.out.println(ok ? "✔ Status updated." : "✘ Failed.");
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }

    private void viewOrderDetails() {
        System.out.print("\nEnter Order ID: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Order order = orderService.getOrder(id);
            if (order == null) { System.out.println("Order not found."); return; }
            List<OrderItem> items = orderService.getOrderItems(id);
            Bill bill = new Bill(order.getOrderId(),
                    order.getTotalAmount(), order.getTotalAmount() * 0.05,
                    0, order.getTotalAmount() * 1.05);
            billService.printBill(order, items, "Customer #" + order.getUserId(), bill);
        } catch (NumberFormatException e) { System.out.println("Invalid."); }
    }

    private void viewStatistics() {
        List<Order> all = orderService.getAllOrders();
        long total     = all.size();
        long delivered = all.stream().filter(o -> "DELIVERED".equals(o.getStatus())).count();
        long cancelled = all.stream().filter(o -> "CANCELLED".equals(o.getStatus())).count();
        double revenue = all.stream()
                .filter(o -> "DELIVERED".equals(o.getStatus()))
                .mapToDouble(Order::getTotalAmount).sum();

        System.out.println("\n📊 Order Statistics");
        System.out.println("Total Orders    : " + total);
        System.out.println("Delivered       : " + delivered);
        System.out.println("Cancelled       : " + cancelled);
        System.out.printf ("Total Revenue   : ₹%.2f%n", revenue);
    }
}
