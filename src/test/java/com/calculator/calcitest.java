package com.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class calcitest {

    calci c = new calci();

    @Test
    void testAdd() {
        assertEquals(5, c.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(2, c.subtract(6, 4));
    }

    @Test
    void testMultiply() {
        assertEquals(12, c.multiply(3, 4));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, c.divide(10, 4), 0.0001);
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> c.divide(10, 0));
    }
}
