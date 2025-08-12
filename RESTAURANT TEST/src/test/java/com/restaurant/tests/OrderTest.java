
package com.restaurant.tests;

import com.restaurant.Order;
import com.restaurant.OrderItem;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    static Stream<Arguments> orderProvider() {
        // Provide a variety of specs. Expected total will be computed in the test to avoid human error.
        return Stream.of(
            Arguments.of("Burger:8.5:2"),
            Arguments.of("Pizza:12.0:1;Cola:2.0:3"),
            Arguments.of("Fries:3.5:4"),
            Arguments.of("Sushi:15.0:2;Tea:1.5:2"),
            Arguments.of("Taco:4.5:3;Juice:3.0:2"),
            Arguments.of("Sandwich:5.0:1;Coffee:2.5:1"),
            Arguments.of("Pasta:10.0:2;Water:1.0:4"),
            Arguments.of("Noodles:7.0:3;Beer:5.0:2"),
            Arguments.of("Steak:20.0:1;Wine:20.0:1"),
            Arguments.of("Salad:6.0:2;Smoothie:4.0:1"),
            Arguments.of("ItemA:1.0:1"),
            Arguments.of("ItemB:0.5:10"),
            Arguments.of("X:2.2:3;Y:3.3:2;Z:1.1:5"),
            Arguments.of("A:1.0:10;B:2.0:5"),
            Arguments.of("C:0.99:100"),
            Arguments.of("D:10.0:1;E:0.5:2;F:0.25:4"),
            Arguments.of("G:3.0:3;H:4.0:2"),
            Arguments.of("I:2.5:4;J:1.0:5"),
            Arguments.of("K:6.0:2;L:7.0:1"),
            Arguments.of("M:8.0:1;N:2.0:2"),
            Arguments.of("O:0.1:10;P:0.2:5"),
            Arguments.of("Q:9.0:2;R:3.0:3"),
            Arguments.of("S:4.4:4;T:1.1:1"),
            Arguments.of("U:2.0:2;V:2.0:3"),
            Arguments.of("W:5.5:2;X2:1.5:4"),
            Arguments.of("Y2:3.3:3;Z2:2.2:2"),
            Arguments.of("AA:1.0:1;BB:1.0:2;CC:1.0:3"),
            Arguments.of("DD:2.5:2;EE:3.5:1"),
            Arguments.of("FF:10.0:3"),
            Arguments.of("GG:0.01:1000"),
            Arguments.of("HH:0.99:10;II:1.01:10"),
            Arguments.of("JJ:4.0:5;KK:2.0:2"),
            Arguments.of("LL:3.0:3;MM:3.0:3"),
            Arguments.of("NN:7.5:2;OO:2.5:2"),
            Arguments.of("PP:1.2:5;QQ:0.8:5"),
            Arguments.of("RR:2.2:2;SS:3.3:1"),
            Arguments.of("TT:5.0:1;UU:6.0:1"),
            Arguments.of("VV:2.5:4;WW:1.5:2"),
            Arguments.of("XX:9.0:1;YY:0.5:2"),
            Arguments.of("ZZ:4.4:2;AAA:2.2:2"),
            Arguments.of("BBB:1.0:50"),
            Arguments.of("CCC:2.0:25"),
            Arguments.of("DDD:3.0:10"),
            Arguments.of("EEE:1.5:20"),
            Arguments.of("FFF:0.99:30"),
            Arguments.of("GGG:4.4:3")
        );
    }

    Order buildOrderFromSpec(String spec) {
        Order o=new Order();
        if (spec==null || spec.isEmpty()) return o;
        String[] parts = spec.split(";");
        for(String p: parts){
            String[] f = p.split(":");
            String name = f[0];
            double price = Double.parseDouble(f[1]);
            int qty = Integer.parseInt(f[2]);
            o.addItem(new OrderItem(name, price, qty));
        }
        return o;
    }

    double computeExpected(String spec){
        if (spec==null || spec.isEmpty()) return 0.0;
        String[] parts = spec.split(";");
        double sum=0.0;
        for(String p: parts){
            String[] f = p.split(":");
            double price = Double.parseDouble(f[1]);
            int qty = Integer.parseInt(f[2]);
            sum += price * qty;
        }
        return sum;
    }

    @ParameterizedTest(name = "{index} => spec={0}")
    @MethodSource("orderProvider")
    void totalCalculation(String spec) {
        double expected = computeExpected(spec);
        Order o = buildOrderFromSpec(spec);
        assertEquals(expected, o.getTotal(), 0.0001);
    }

    @Test
    void removeAndClearBehavior() {
        Order o = new Order();
        o.addItem(new OrderItem("A",2.0,2));
        o.addItem(new OrderItem("B",1.0,1));
        assertEquals(2, o.getItemCount());
        assertTrue(o.removeItem("A"));
        assertEquals(1, o.getItemCount());
        o.clear();
        assertEquals(0, o.getItemCount());
    }

    @Test
    void invalidAddNull() {
        Order o = new Order();
        assertThrows(IllegalArgumentException.class, ()-> o.addItem(null));
    }

}
