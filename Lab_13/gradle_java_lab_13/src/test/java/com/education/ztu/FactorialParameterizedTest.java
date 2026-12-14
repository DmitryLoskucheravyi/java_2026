package com.education.ztu;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.junit.runners.Parameterized.Parameters;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;

/**
 * Завдання 3: параметризований тест стандартним раннером Parameterized.
 */
@RunWith(Parameterized.class)
public class FactorialParameterizedTest {

    @Parameters(name = "{index}: {0}! = {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {0, 1L},
                {1, 1L},
                {5, 120L},
                {10, 3_628_800L},
                {15, 1_307_674_368_000L},
        });
    }

    @Parameter(0)
    public int n;

    @Parameter(1)
    public long expected;

    @Test
    public void factorialMatchesExpected() {
        assertEquals(expected, new Calculator().factorial(n));
    }
}
