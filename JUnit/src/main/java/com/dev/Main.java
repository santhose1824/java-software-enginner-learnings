package com.dev;

import com.dev.calculatorTesting.Calculator;
import com.dev.factorialTesting.Factorial;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        calculator(input);
        factorial(input);
    }

    public static void calculator(Scanner input){
        Calculator calculator = new Calculator();
        System.out.println("Calculator Enter numbers and chose the operation");
        int num1  = input.nextInt();
        int num2 = input.nextInt();
        char operator = input.next().charAt(0);
        switch (operator) {
            case '+' :
                System.out.println("The addition of 2 numbers is : "+calculator.calculate(num1, num2, operator));
                break;
            case '-':
                System.out.println("The subtraction of 2 numbers is : "+calculator.calculate(num1, num2, operator));
                break;
            case '*':
                System.out.println("The multiplication of 2 numbers is : "+calculator.calculate(num1, num2, operator));
                break;
            case '/':
                System.out.println("The division of 2 numbers is : "+calculator.calculate(num1, num2, operator));
        }
    }

    public static void factorial(Scanner input){
        Factorial factorial = new Factorial();
        System.out.println("Factorial");
        int num = input.nextInt();
        System.out.println("Factorial of given number is  : "+factorial.factorial(num));
    }
}
