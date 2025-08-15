package Lesson_7_testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    @Test
    public void testFactorial() {
        Assert.assertEquals(Calculator.factorial(0), 1);
        Assert.assertEquals(Calculator.factorial(1), 1);
        Assert.assertEquals(Calculator.factorial(5), 120);
        Assert.assertEquals(Calculator.factorial(10), 3628800);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        Calculator.factorial(-1);
    }

    @Test
    public void testTriangleArea() {
        Assert.assertEquals(Calculator.triangleArea(6, 4), 12.0);
        Assert.assertEquals(Calculator.triangleArea(0, 10), 0.0);
        Assert.assertEquals(Calculator.triangleArea(5, 0), 0.0);
        Assert.assertEquals(Calculator.triangleArea(10, 5), 25.0);
    }

    @Test
    public void testAdd() {
        Assert.assertEquals(Calculator.add(2, 3), 5);
        Assert.assertEquals(Calculator.add(-2, 1), -1);
        Assert.assertEquals(Calculator.add(0, 0), 0);
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(Calculator.subtract(3, 2), 1);
        Assert.assertEquals(Calculator.subtract(-2, 1), -3);
        Assert.assertEquals(Calculator.subtract(0, 0), 0);
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(Calculator.multiply(2, 3), 6);
        Assert.assertEquals(Calculator.multiply(-1, 2), -2);
        Assert.assertEquals(Calculator.multiply(0, 5), 0);
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(Calculator.divide(10, 5), 2.0);
        Assert.assertEquals(Calculator.divide(-10, 5), -2.0);
        Assert.assertEquals(Calculator.divide(1, 2), 0.5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        Calculator.divide(10, 0);
    }

    @Test
    public void testCompare() {
        Assert.assertEquals(Calculator.compare(5, 5), 0);
        Assert.assertTrue(Calculator.compare(3, 2) > 0);
        Assert.assertTrue(Calculator.compare(2, 3) < 0);
    }
}