package com.javaguides.annotations;

import com.javaguides.Calculator;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderCalculatorTest {

    @Order(1)
    @Test
    void testAdd(){
        Calculator calculator = new Calculator();
        assertEquals(5,calculator.add(2,3));
    }

    @Order(2)
    @Test
    void testSubtract(){
        Calculator calculator = new Calculator();
        assertEquals(2,calculator.subtract(5,3));
    }

    @Order(3)
    @Test
    void testMultiplication(){
        Calculator calculator = new Calculator();
        assertEquals(15,calculator.multiplication(5,3));
    }

    @Order(4)
    @Test
    void testDivide(){
        Calculator calculator = new Calculator();
        assertEquals(5,calculator.divide(10,2));
    }
}
