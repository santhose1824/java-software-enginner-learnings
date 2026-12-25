package com.dev.afterAllExample;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcOpTest {

    static private CalcOp calc;


    @BeforeAll
    static void setUp(){
        calc = new CalcOp();
        System.out.println("Called Before All methods");
    }

    @AfterAll
    static void tearDown(){
        calc = null;
        System.out.println("Called After All methods");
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