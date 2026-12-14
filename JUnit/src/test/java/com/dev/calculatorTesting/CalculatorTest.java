package com.dev.calculatorTesting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    void testAdd(){
        assertEquals(30,calculator.calculate(10,20,'+'));
    }


    @Test
    void testSubtract(){
        assertEquals(-10,calculator.calculate(0,10,'-'));
    }

    @Test
    void testMultiply(){
        assertEquals(200,calculator.calculate(10,20,'*'));
    }

    @Test
    void testDivide(){
        assertEquals(10,calculator.calculate(200,20,'/'));
    }

    @Test
    void testDivideByZero(){
        assertThrows(
                ArithmeticException.class,
                () -> calculator.calculate(10,0,'/')
        );
    }

    @Test
    void testInvalidOperator(){
        assertThrows(
                IllegalArgumentException.class,
                ()-> calculator.calculate(10,20,'%')
        );
    }

}
