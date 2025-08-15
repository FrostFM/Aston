package Lesson_7_junit5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    @DisplayName("Тест на проверку метода расчёта факториала")
    void factorial() {
        assertEquals(1, Calculator.factorial(0));
        assertEquals(1, Calculator.factorial(1));
        assertEquals(120, Calculator.factorial(5));
        assertEquals(3628800, Calculator.factorial(10));
    }

    @Test
    @DisplayName("Тест на проверку метода расчёта площади треугольника")
    void triangleArea() {
        assertEquals(12.0, Calculator.triangleArea(6, 4), 0.0001);
        assertEquals(0.0, Calculator.triangleArea(0, 10), 0.0001);
        assertEquals(0.0, Calculator.triangleArea(5, 0), 0.0001);
        assertEquals(25.0, Calculator.triangleArea(10, 5), 0.0001);
    }

    @Test
    @DisplayName("Тест на проверку метода сложения")
    void add() {
        assertEquals(5, Calculator.add(2, 3));
        assertEquals(-1, Calculator.add(-2, 1));
        assertEquals(0, Calculator.add(0, 0));
    }

    @Test
    @DisplayName("Тест на проверку метода разности")
    void subtract() {
        assertEquals(1, Calculator.subtract(3, 2));
        assertEquals(-3, Calculator.subtract(-2, 1));
        assertEquals(0, Calculator.subtract(0, 0));
    }

    @Test
    @DisplayName("Тест на проверку метода умножения")
    void multiply() {
        assertEquals(6, Calculator.multiply(2, 3));
        assertEquals(-2, Calculator.multiply(-1, 2));
        assertEquals(0, Calculator.multiply(0, 5));
    }

    @Test
    @DisplayName("Тест на проверку метода деления")
    void divide() {
        assertEquals(2.0, Calculator.divide(10, 5), 0.0001);
        assertEquals(-2.0, Calculator.divide(-10, 5), 0.0001);
        assertEquals(0.5, Calculator.divide(1, 2), 0.0001);
        // Проверка деления на ноль
        assertThrows(ArithmeticException.class, () -> Calculator.divide(10, 0));
    }

    @Test
    @DisplayName("Тест на проверку метода сравнения")
    void compare() {
        assertEquals(0, Calculator.compare(5, 5));
        assertTrue(Calculator.compare(3, 2) > 0);
        assertTrue(Calculator.compare(2, 3) < 0);
    }
}