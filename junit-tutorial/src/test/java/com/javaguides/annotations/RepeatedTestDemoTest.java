package com.javaguides.annotations;

import com.javaguides.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RepeatedTestDemoTest {
    @BeforeEach
    void setUp(){
        System.out.println("setUp method calling..");
    }
    @AfterEach
    void tearDown(){
        System.out.println("tearDown method calling..");
    }

    @BeforeAll
    static void setUpBeforeClass(){
        System.out.println("setUpBeforeClass method calling....");
    }
    @AfterAll
    static void tearDownAfterClass(){
        System.out.println("tearDownAfterClass method calling....");
    }

//    @RepeatedTest(5)
    @RepeatedTest(value = 5,name = RepeatedTest.LONG_DISPLAY_NAME)
    @DisplayName("Addition")
    void addTest(){
        Calculator calculator = new Calculator();
        int add = calculator.add(1, 2);
        int expected = 3;
        assertEquals(expected,add);
        System.out.println("addTest method calling");
    }
}
