package org.example;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    @Test
    public void testAdd() {
        String msg = "calculator adds numbers";
        int expected = 3;
        int actual = Calculator.add(1, 2);
        assertEquals(expected, actual, msg);
    }

    @Test
    public void testNegativeAdd() {
        String msg = "calc deals with negatives properly";
        int expected = 3;
        int actual = Calculator.add(5, -2);
        assertEquals(expected, actual, msg);
    }

    @Test
    public void testLargeAdd() {
        String msg = "calc adds large numbers properly";
        int expected = 1357453;
        int actual = Calculator.add(1000000, 357453);
        assertEquals(expected, actual, msg);
    }
}