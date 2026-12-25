package com.dev.displayTestNamesExample;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator operations testing ")
class CalcTest {

    Calc calc = new Calc();

    @DisplayName("Testing addition of 2 numbers ")
    @Test
    void addTest() {
        int result  = calc.add(1,2);
        assertEquals(3, result);
    }

    @DisplayName("Testing subtraction of 2 numbers ")
    @Test
    void subTest() {
        int result = calc.sub(1,2);
        assertEquals(-1, result);
    }

    @DisplayName("Testing multiplication of 2 numbers ")
    @Test
    void mulTest() {
        int result = calc.mul(1,2);
        assertEquals(2, result);

    }

    @DisplayName("Testing division of 2 numbers")
    @Test
    void divTest() {
        int result = calc.div(2,1);
        assertEquals(2, result);
    }

    @DisplayName("Testing whether the denominator is zero ")
    @Test
    void divByZero() {
        assertThrows(ArithmeticException.class, () -> calc.div(0,0),"Denominator should not be 0");
    }
}