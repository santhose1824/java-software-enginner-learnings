package com.dev.factorialTesting;

public class Factorial {
    public int factorial(int num){
        if (num < 0){
            throw new IllegalArgumentException("Negative numbers not allowed");
        }
        if(num > 20){
            throw new IllegalArgumentException("Number too large for input type");
        }
        if(num == 0 || num == 1){
            return 1;
        }
        return num * factorial(num-1);
    }
}
