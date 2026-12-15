
package com.main;

public class Test {

    public boolean isPositive(int num) {
        if (num > 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isEven(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isEqual(int a, int b) {
        if (a == b) {
            return true;
        } else {
            return false;
        }
    }

    public String calculate(int a, int b) {
        return "Result: " + (a + b);
    }

    public String operation(int a, int b, char operator) {

        if (operator == '+') {
            return "Result: " + (a + b);
        } else if (operator == '-') {
            return "Result: " + (a - b);
        } else if (operator == '*') {
            return "Result: " + (a * b);
        } else if (operator == '/') {
            return "Result: " + (a / b);
        } else {
            return null;
        }
    }

    public boolean greater(int num) {
        if (num > 100) {
            return true;
        } else {
            return false;
        }
    }
}
