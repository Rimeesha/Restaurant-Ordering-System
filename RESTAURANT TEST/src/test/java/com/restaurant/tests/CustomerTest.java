
package com.restaurant.tests;

import com.restaurant.Customer;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {
    @ParameterizedTest
    @CsvSource({
        "C1,John",
        "C2,Mary",
        "C3,Ali",
        "C4,Asha",
        "C5,Lee",
        "C6,Sam",
        "C7,Nina",
        "C8,Omar",
        "C9,Zara",
        "C10,Ken"
    })
    void createCustomer(String id, String name){
        Customer c = new Customer(id, name);
        assertEquals(id, c.getId());
        assertEquals(name, c.getName());
        assertEquals(0, c.getLoyaltyPoints());
    }

    @Test
    void pointsOperations() {
        Customer c = new Customer("c100","Test");
        c.addPoints(50);
        assertEquals(50, c.getLoyaltyPoints());
        c.redeemPoints(20);
        assertEquals(30, c.getLoyaltyPoints());
        assertThrows(IllegalArgumentException.class, ()-> c.redeemPoints(100));
    }
}
