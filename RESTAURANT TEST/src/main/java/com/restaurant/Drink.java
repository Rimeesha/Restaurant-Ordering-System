
package com.restaurant;

public abstract class Drink {
    protected String name;
    protected double price;
    protected int quantity;

    public Drink(String name, double price) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("name");
        if (price < 0) throw new IllegalArgumentException("price");
        this.name = name;
        this.price = price;
        this.quantity = 1;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int q) {
        if (q < 0) throw new IllegalArgumentException("quantity");
        this.quantity = q;
    }
    public double totalPrice() { return price * quantity; }
    @Override public String toString(){ return name + " x"+quantity + " RM"+price; }
}
