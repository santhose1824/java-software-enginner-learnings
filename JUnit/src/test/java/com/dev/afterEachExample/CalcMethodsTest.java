package com.dev.afterEachExample;

import com.dev.beforeEachExample.CalculatorMethods;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcMethodsTest {

    private CalculatorMethods calc;

    @BeforeEach
    void setUp(){
        calc = new CalculatorMethods();
        System.out.println("Before each test called");
    }

    @AfterEach
    void tearDown(){
        calc = null;
        System.out.println("After each test called");
    }

    @Test
    void addTest() {
        int result  = calc.add(1,2);
        assertEquals(3, result);
    }

    @Test
    void subTest() {

        int result = calc.sub(1,2);
        assertEquals(-1, result);
    }


    @Test
    void mulTest() {
        int result = calc.mul(1,2);
        assertEquals(2, result);

    }


    @Test
    void divTest() {
        int result = calc.div(2,1);
        assertEquals(2, result);
    }


    @Test
    void divByZero() {
        assertThrows(ArithmeticException.class, () -> calc.div(0,0),"Denominator should not be 0");
    }

}