package com.dev.calculatorTesting;

import java.util.Scanner;

public class Calculator {

    public int calculate(int num1, int num2, char operator){
        switch (operator) {
            case '+':
                return num1 + num2;

            case '-':
                return num1 - num2;

            case '*':
                return num1 * num2;

            case '/':
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return num1 / num2;

            default:
                throw new IllegalArgumentException("Invalid operator");
        }
    }

}
