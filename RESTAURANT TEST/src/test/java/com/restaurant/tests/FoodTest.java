
package com.restaurant.tests;

import com.restaurant.Food;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FoodTest {
    @ParameterizedTest
    @CsvSource({
        "Burger,8.5,500",
        "Pizza,12.0,800",
        "Salad,6.0,200",
        "Fries,3.5,350",
        "Steak,20.0,700",
        "Pasta,10.0,600",
        "Noodles,7.0,450",
        "Sushi,15.0,300",
        "Taco,4.5,400",
        "Sandwich,5.0,250"
    })
    void createFood(String name, double price, int cal){
        Food f=new Food(name, price, cal);
        assertEquals(name, f.getName());
        assertEquals(price, f.getPrice());
        assertEquals(cal, f.getCalories());
    }

    @Test
    void invalidCalories(){
        assertThrows(IllegalArgumentException.class, () -> new Food("Bad",5.0,-10));
    }
}
