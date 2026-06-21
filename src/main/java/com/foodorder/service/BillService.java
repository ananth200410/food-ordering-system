// ── BillService.java ──────────────────────────────────────
package com.foodorder.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.foodorder.dao.BillDAO;
import com.foodorder.model.Bill;
import com.foodorder.model.Order;
import com.foodorder.model.OrderItem;

public class BillService {

    private static final double TAX_RATE     = 0.05;   // 5% GST
    private static final double DISCOUNT_PCT = 0.0;    // extend for promo codes

    private final BillDAO   billDAO   = new BillDAO();

    public Bill generateBill(Order order, List<OrderItem> items, String customerName) {
        double subtotal   = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
        double tax        = subtotal * TAX_RATE;
        double discount   = subtotal * DISCOUNT_PCT;
        double grandTotal = subtotal + tax - discount;

        Bill bill = new Bill(order.getOrderId(), subtotal, tax, discount, grandTotal);

        // Write to file
        String path = writeBillToFile(order, items, customerName, bill);
        bill.setFilePath(path);

        // Persist to DB
        try {
            billDAO.saveBill(bill);
        } catch (SQLException e) {
            System.err.println("Bill DB save error: " + e.getMessage());
        }

        printBill(order, items, customerName, bill);
        return bill;
    }

    private String writeBillToFile(Order order, List<OrderItem> items,
                                   String customerName, Bill bill) {
        // Create bills directory if absent
        File dir = new File("bills");
        if (!dir.exists()) dir.mkdirs();

        String fileName = "bills/Bill_Order_" + order.getOrderId() + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println(buildBillText(order, items, customerName, bill));
            System.out.println("📄 Bill saved to: " + fileName);
        } catch (IOException e) {
            System.err.println("File write error: " + e.getMessage());
        }
        return fileName;
    }

    private String buildBillText(Order order, List<OrderItem> items,
                                 String customerName, Bill bill) {
        String line  = "=".repeat(55);
        String dline = "-".repeat(55);
        String now   = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        StringBuilder sb = new StringBuilder();
        sb.append(line).append("\n");
        sb.append("         ONLINE FOOD ORDERING SYSTEM\n");
        sb.append("                   TAX INVOICE\n");
        sb.append(line).append("\n");
        sb.append(String.format("Order ID   : #%d%n", order.getOrderId()));
        sb.append(String.format("Customer   : %s%n", customerName));
        sb.append(String.format("Date/Time  : %s%n", now));
        sb.append(String.format("Status     : %s%n", order.getStatus()));
        sb.append(dline).append("\n");
        sb.append(String.format("%-28s %4s %10s%n", "Item", "Qty", "Amount"));
        sb.append(dline).append("\n");

        for (OrderItem oi : items) {
            sb.append(String.format("%-28s x%-3d Rs.%8.2f%n",
                    oi.getItemName(), oi.getQuantity(), oi.getSubtotal()));
            sb.append(String.format("  @ Rs.%.2f each%n", oi.getUnitPrice()));
        }

        sb.append(dline).append("\n");
        sb.append(String.format("%-35s Rs.%8.2f%n", "Subtotal", bill.getSubtotal()));
        sb.append(String.format("%-35s Rs.%8.2f%n", "GST (5%)", bill.getTaxAmount()));
        if (bill.getDiscount() > 0)
            sb.append(String.format("%-35s Rs.%8.2f%n", "Discount", -bill.getDiscount()));
        sb.append(line).append("\n");
        sb.append(String.format("%-35s Rs.%8.2f%n", "GRAND TOTAL", bill.getGrandTotal()));
        sb.append(line).append("\n");
        sb.append("  Thank you for ordering! Enjoy your meal! \n");
        sb.append(line).append("\n");
        return sb.toString();
    }

    public void printBill(Order order, List<OrderItem> items,
                          String customerName, Bill bill) {
        System.out.println(buildBillText(order, items, customerName, bill));
    }
}
