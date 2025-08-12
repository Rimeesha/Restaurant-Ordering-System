
package com.restaurant;

public class Food {
    private String name;
    private double price;
    private int calories;

    public Food(String name, double price, int calories) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("name");
        if (price < 0) throw new IllegalArgumentException("price");
        if (calories < 0) throw new IllegalArgumentException("calories");
        this.name = name;
        this.price = price;
        this.calories = calories;
    }
    public String getName(){ return name; }
    public double getPrice(){ return price; }
    public int getCalories(){ return calories; }
    @Override public String toString(){ return name + " RM"+price; }
}
