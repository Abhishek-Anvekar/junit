package com.javaguides.annotations;

import com.javaguides.Calculator;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class DisabledCalculatorTest {

    @Disabled("Disabled till bug is fixed")
    @Test
    public void addTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.add(1, 2);
        int expected = 3;
        assertEquals(expected,actual);
    }

    @Disabled("Disabled till bug is fixed")
    @Test
    public void subtractTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.subtract(3, 2);
        int expected = 1;
        assertEquals(expected,actual);
    }

    @Test
    public void multiplicationTest(){
        Calculator calculator = new Calculator();
        int actual = calculator.multiplication(3, 2);
        int expected = 6;
        assertEquals(expected,actual);
    }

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
