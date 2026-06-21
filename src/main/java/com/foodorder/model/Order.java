// ── Order.java ────────────────────────────────────────────
package com.foodorder.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int           orderId;
    private int           userId;
    private Timestamp     orderDate;
    private String        status;
    private double        totalAmount;
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}
    public Order(int userId) { this.userId = userId; this.status = "PENDING"; }

    public int           getOrderId()    { return orderId;     }
    public void          setOrderId(int i){ this.orderId = i;  }
    public int           getUserId()     { return userId;      }
    public void          setUserId(int u){ this.userId = u;    }
    public Timestamp     getOrderDate()  { return orderDate;   }
    public void          setOrderDate(Timestamp t){ this.orderDate = t; }
    public String        getStatus()     { return status;      }
    public void          setStatus(String s){ this.status = s; }
    public double        getTotalAmount(){ return totalAmount;  }
    public void          setTotalAmount(double t){ this.totalAmount = t; }
    public List<OrderItem> getItems()    { return items;       }
    public void          setItems(List<OrderItem> it){ this.items = it; }
    public void          addItem(OrderItem oi){ items.add(oi); }
}
