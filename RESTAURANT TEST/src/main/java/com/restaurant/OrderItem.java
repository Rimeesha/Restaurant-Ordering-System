
package com.restaurant;

public class OrderItem {
    private String name;
    private double unitPrice;
    private int quantity;

    public OrderItem(String name, double unitPrice, int quantity) {
        if (name==null || name.isEmpty()) throw new IllegalArgumentException("name");
        if (unitPrice < 0) throw new IllegalArgumentException("unitPrice");
        if (quantity <= 0) throw new IllegalArgumentException("quantity");
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }
    public String getName(){ return name; }
    public double getUnitPrice(){ return unitPrice; }
    public int getQuantity(){ return quantity; }
    public double total(){ return unitPrice * quantity; }
    @Override public String toString(){ return name + " x" + quantity + " RM" + unitPrice; }
}
