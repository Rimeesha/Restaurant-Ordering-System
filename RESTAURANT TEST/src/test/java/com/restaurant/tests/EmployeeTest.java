
package com.restaurant.tests;

import com.restaurant.Employee;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {
    @ParameterizedTest
    @CsvSource({
        "E1,John,Chef",
        "E2,Mary,Waiter",
        "E3,Ali,Manager",
        "E4,Asha,Cashier",
        "E5,Lee,Cleaner",
        "E6,Sam,Chef",
        "E7,Nina,Waiter",
        "E8,Omar,Manager",
        "E9,Zara,Cashier",
        "E10,Ken,Supervisor"
    })
    void createEmployee(String id, String name, String role){
        Employee e = new Employee(id,name,role);
        assertEquals(id, e.getId());
        assertEquals(name, e.getName());
        assertEquals(role, e.getRole());
    }

    @Test
    void invalidEmployee() {
        assertThrows(IllegalArgumentException.class, ()-> new Employee("","x","y"));
    }
}
