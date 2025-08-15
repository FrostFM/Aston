package Lesson_7_junit5;

public class Calculator {

    // Метод для вычисления факториала
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative number");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Метод для вычисления площади треугольника
    public static double triangleArea(double base, double height) {
        return (base * height) / 2;
    }

    // Методы для арифметических операций
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return (double) a / b;
    }

    // Метод для сравнения двух чисел
    public static int compare(int a, int b) {
        return Integer.compare(a, b);
    }
}