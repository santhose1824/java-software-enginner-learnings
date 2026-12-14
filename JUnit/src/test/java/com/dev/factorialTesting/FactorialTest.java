package com.dev.factorialTesting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {
    Factorial factorial = new Factorial();

    @Test
    void factorialTest(){
        assertEquals(120,factorial.factorial(5));
    }


    @Test
    void negativeFactorialTest(){
        assertThrows(IllegalArgumentException.class, () -> factorial.factorial(-1));
    }

    @Test
    void inputTest(){
        assertThrows(IllegalArgumentException.class, () -> factorial.factorial(21));
    }
}