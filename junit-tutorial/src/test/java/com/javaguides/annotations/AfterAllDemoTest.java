package com.javaguides.annotations;

import com.javaguides.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class AfterAllDemoTest {

    static Calculator calculator;

    @BeforeAll
    static void setUpBeforeAllClass(){
        calculator = new Calculator();
        System.out.println("setUpBeforeAllClass method is calling..");
    }

    @AfterAll
    static void tearDownAfterAllClass(){
        calculator = null;
        System.out.println("tearDownAfterAllClass method calling..");
    }

//    @BeforeEach
//    void setUp(){
//        calculator = new Calculator();
//        System.out.println("setUp method calling");
//    }
    @Test
    public void addTest(){
        int actual = calculator.add(1, 2);
        int expected = 3;
        assertEquals(expected,actual);
        System.out.println("addTest method calling");
    }

    @Test
    public void subtractTest(){
        int actual = calculator.subtract(3, 2);
        int expected = 1;
        assertEquals(expected,actual);
        System.out.println("subtraction method calling");
    }

    @Test
    public void multiplicationTest(){
        int actual = calculator.multiplication(3, 2);
        int expected = 6;
        assertEquals(expected,actual);
        System.out.println("multiplication method calling");
    }

    @Test
    public void divideTest(){
        int actual = calculator.divide(4, 2);
        int expected = 2;
        assertEquals(expected,actual);

        ArithmeticException exception = assertThrowsExactly(ArithmeticException.class, () -> {
            calculator.divide(4, 0);
        });
        assertEquals("divided by zero",exception.getMessage());

        System.out.println("divide method calling");
    }
}
