package com.javaguides.parameterized;

import com.javaguides.MathUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValueSourceDemoTest {

    @ParameterizedTest
    @ValueSource(ints = {2,4,6,8,10})
    void isEvenTest(int number){
        MathUtils mathUtils = new MathUtils();
        assertTrue(mathUtils.isEven(number));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Hello","Junit","Test"})
    void valueSourceTest(String parameter){
        assertNotNull(parameter);
    }
}
