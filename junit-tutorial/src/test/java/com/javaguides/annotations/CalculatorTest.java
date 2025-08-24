package com.javaguides.annotations;

import com.javaguides.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

@DisplayName("Calculator Operation Test")
public class CalculatorTest {
    @DisplayName("Addition")
    @Test
    public void addTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.add(1, 2);
        int expected = 3;
        assertEquals(expected,actual);
    }

    @DisplayName("Subtraction")
    @Test
    public void subtractTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.subtract(3, 2);
        int expected = 1;
        assertEquals(expected,actual);
    }

    @DisplayName("Multiplication")
    @Test
    public void multiplicationTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.multiplication(3, 2);
        int expected = 6;
        assertEquals(expected,actual);
    }

    @DisplayName("Division")
    @Test
    public void divideTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.divide(4, 2);
        int expected = 2;
        assertEquals(expected,actual);

        ArithmeticException exception = assertThrowsExactly(ArithmeticException.class, () -> {
            calculator.divide(4, 0);
        });
        assertEquals("divided by zero",exception.getMessage());
    }
}
