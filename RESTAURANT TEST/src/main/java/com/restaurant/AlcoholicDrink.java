
package com.restaurant;

public class AlcoholicDrink extends Drink {
    private double alcoholPercentage;
    public AlcoholicDrink(String name, double price, double alcoholPercentage) {
        super(name, price);
        if (alcoholPercentage < 0 || alcoholPercentage > 100) throw new IllegalArgumentException("alcohol");
        this.alcoholPercentage = alcoholPercentage;
    }
    public double getAlcoholPercentage(){ return alcoholPercentage; }
}
