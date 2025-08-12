
package com.restaurant.tests;

import com.restaurant.AlcoholicDrink;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class AlcoholicDrinkTest {
    @ParameterizedTest(name = "{index} => name={0}, price={1}, alcohol={2}")
    @CsvSource({
        "Beer,5.0,5.0",
        "Wine,20.0,12.5",
        "Whiskey,50.0,40.0",
        "Cider,6.5,4.5",
        "Vodka,30.0,37.5",
        "Rum,25.0,40.0",
        "Tequila,35.0,38.0",
        "Sake,15.0,15.0",
        "Port,18.0,20.0",
        "Brandy,40.0,35.0"
    })
    void createValidAlcoholic(String name, double price, double alcohol) {
        AlcoholicDrink d=new AlcoholicDrink(name, price, alcohol);
        assertEquals(name, d.getName());
        assertEquals(price, d.getPrice());
        assertEquals(alcohol, d.getAlcoholPercentage());
    }

    @Test
    void invalidAlcoholPercentageLow() {
        assertThrows(IllegalArgumentException.class, ()-> new AlcoholicDrink("Bad",10.0,-1.0));
    }
    @Test
    void invalidAlcoholPercentageHigh() {
        assertThrows(IllegalArgumentException.class, ()-> new AlcoholicDrink("Bad",10.0,150.0));
    }
}
