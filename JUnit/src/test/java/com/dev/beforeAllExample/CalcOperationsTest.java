package com.dev.beforeAllExample;

import com.dev.beforeEachExample.CalculatorMethods;
import com.dev.disabledTestExample.CalculatorOperations;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcOperationsTest {
    static private CalculatorOperations calc;


    @BeforeAll
    static void setUp(){
        calc = new CalculatorOperations();
        System.out.println("Called Before All methods");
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