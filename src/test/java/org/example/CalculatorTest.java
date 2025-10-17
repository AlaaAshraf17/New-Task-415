package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private final Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    void testDivide() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }

    @Test
    void testIsPrime() {
        assertTrue(calc.isPrime(2));
        assertTrue(calc.isPrime(3));
        assertFalse(calc.isPrime(1));
        assertFalse(calc.isPrime(4));
        assertTrue(calc.isPrime(13));
    }
}
