// ── Bill.java ─────────────────────────────────────────────
package com.foodorder.model;

import java.sql.Timestamp;

public class Bill {
    private int       billId;
    private int       orderId;
    private double    subtotal;
    private double    taxAmount;
    private double    discount;
    private double    grandTotal;
    private Timestamp billDate;
    private String    filePath;

    public Bill() {}
    public Bill(int orderId, double subtotal, double taxAmount,
                double discount, double grandTotal) {
        this.orderId    = orderId;
        this.subtotal   = subtotal;
        this.taxAmount  = taxAmount;
        this.discount   = discount;
        this.grandTotal = grandTotal;
    }

    public int       getBillId()         { return billId;    }
    public void      setBillId(int b)    { this.billId = b;  }
    public int       getOrderId()        { return orderId;   }
    public void      setOrderId(int o)   { this.orderId = o; }
    public double    getSubtotal()       { return subtotal;  }
    public void      setSubtotal(double s){ this.subtotal = s; }
    public double    getTaxAmount()      { return taxAmount; }
    public void      setTaxAmount(double t){ this.taxAmount = t; }
    public double    getDiscount()       { return discount;  }
    public void      setDiscount(double d){ this.discount = d; }
    public double    getGrandTotal()     { return grandTotal; }
    public void      setGrandTotal(double g){ this.grandTotal = g; }
    public Timestamp getBillDate()       { return billDate;  }
    public void      setBillDate(Timestamp b){ this.billDate = b; }
    public String    getFilePath()       { return filePath;  }
    public void      setFilePath(String f){ this.filePath = f; }
}
