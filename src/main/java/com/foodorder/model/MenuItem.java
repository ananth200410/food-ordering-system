// ── MenuItem.java ─────────────────────────────────────────
package com.foodorder.model;

public class MenuItem {
    private int     itemId;
    private String  name;
    private String  description;
    private double  price;
    private int     categoryId;
    private String  categoryName;
    private boolean available;

    public MenuItem() {}

    public MenuItem(String name, String description, double price,
                    int categoryId, boolean available) {
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.categoryId  = categoryId;
        this.available   = available;
    }

    public int     getItemId()       { return itemId;       }
    public void    setItemId(int i)  { this.itemId = i;     }
    public String  getName()         { return name;         }
    public void    setName(String n) { this.name = n;       }
    public String  getDescription()  { return description;  }
    public void    setDescription(String d) { this.description = d; }
    public double  getPrice()        { return price;        }
    public void    setPrice(double p){ this.price = p;      }
    public int     getCategoryId()   { return categoryId;   }
    public void    setCategoryId(int c){ this.categoryId = c; }
    public String  getCategoryName() { return categoryName; }
    public void    setCategoryName(String c){ this.categoryName = c; }
    public boolean isAvailable()     { return available;    }
    public void    setAvailable(boolean a){ this.available = a; }

    @Override
    public String toString() {
        return String.format("%-4d %-30s %-20s ₹%-8.2f %s",
                itemId, name, categoryName, price,
                available ? "[Available]" : "[Unavailable]");
    }
}
