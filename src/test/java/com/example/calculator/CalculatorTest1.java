
package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest1 {

    Calculator calculator = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(30, calculator.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, calculator.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, calculator.multiply(10, 20));
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, calculator.divide(20, 4), 0.001);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
    }

    @Test
    public void testNegativeNumbers() {
        assertEquals(-10, calculator.add(-20, 10));
    }

    @Test
    public void testZeroAddition() {
        assertEquals(10, calculator.add(10, 0));
    }

    @Test
    public void testModulus() {
        assertEquals(2, calculator.modulus(10, 4));
    }

    @Test
    public void testNegativeMultiplication() {
        assertEquals(-50, calculator.multiply(-10, 5));
    }
}
