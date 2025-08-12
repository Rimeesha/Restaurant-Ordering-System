
package com.restaurant;

public class JuiceDrink extends Drink {
    private String size; // small/medium/large
    public JuiceDrink(String name, double price, String size) {
        super(name, price);
        if (size == null || (!size.equalsIgnoreCase("small") && !size.equalsIgnoreCase("medium") && !size.equalsIgnoreCase("large")))
            throw new IllegalArgumentException("size");
        this.size = size.toLowerCase();
    }
    public String getSize(){ return size; }
}
