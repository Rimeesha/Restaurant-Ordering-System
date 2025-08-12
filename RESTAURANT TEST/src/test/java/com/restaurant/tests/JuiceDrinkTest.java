
package com.restaurant.tests;

import com.restaurant.JuiceDrink;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JuiceDrinkTest {
    @ParameterizedTest
    @CsvSource({
        "Orange,3.0,small",
        "Apple,4.0,medium",
        "Mango,5.0,large",
        "Grape,2.5,small",
        "Pineapple,4.5,medium",
        "Strawberry,5.5,large",
        "Lemon,2.0,small",
        "Watermelon,6.0,large",
        "Kiwi,3.5,medium",
        "Mixed,5.0,large"
    })
    void createValid(String name, double price, String size){
        JuiceDrink j=new JuiceDrink(name, price, size);
        assertEquals(name, j.getName());
        assertEquals(price, j.getPrice());
        assertEquals(size.toLowerCase(), j.getSize());
    }

    @Test
    void invalidSize() {
        assertThrows(IllegalArgumentException.class, ()-> new JuiceDrink("Bad",3.0,"huge"));
    }
}
