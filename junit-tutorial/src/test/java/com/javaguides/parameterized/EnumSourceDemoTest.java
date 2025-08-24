package com.javaguides.parameterized;

import com.javaguides.Days;
import com.javaguides.MathUtils;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EnumSourceDemoTest {

    @ParameterizedTest
    @EnumSource(value = Days.class, names = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY"})
    void isWeekDayTest(Days day){
        MathUtils mathUtils = new MathUtils();
        assertTrue(mathUtils.isWeekDay(day));
    }
}
