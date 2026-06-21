// ── OrderItem.java ────────────────────────────────────────
package com.foodorder.model;

public class OrderItem {
    private int    orderItemId;
    private int    orderId;
    private int    itemId;
    private String itemName;
    private int    quantity;
    private double unitPrice;

    public OrderItem() {}
    public OrderItem(int itemId, String itemName, int quantity, double unitPrice) {
        this.itemId    = itemId;
        this.itemName  = itemName;
        this.quantity  = quantity;
        this.unitPrice = unitPrice;
    }

    public int    getOrderItemId()     { return orderItemId; }
    public void   setOrderItemId(int i){ this.orderItemId = i; }
    public int    getOrderId()         { return orderId;    }
    public void   setOrderId(int o)    { this.orderId = o;  }
    public int    getItemId()          { return itemId;     }
    public void   setItemId(int i)     { this.itemId = i;   }
    public String getItemName()        { return itemName;   }
    public void   setItemName(String n){ this.itemName = n; }
    public int    getQuantity()        { return quantity;   }
    public void   setQuantity(int q)   { this.quantity = q; }
    public double getUnitPrice()       { return unitPrice;  }
    public void   setUnitPrice(double p){ this.unitPrice = p; }
    public double getSubtotal()        { return quantity * unitPrice; }

    @Override
    public String toString() {
        return String.format("  %-30s x%-3d @ ₹%-8.2f = ₹%.2f",
                itemName, quantity, unitPrice, getSubtotal());
    }
}
