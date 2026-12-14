package com.education.ztu;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

/**
 * Завдання 3: життєвий цикл JUnit 4, assert-методи, позитивні/негативні/виняткові випадки.
 */
public class CalculatorTest {

    private static int testsRun;
    private Calculator calculator;

    @BeforeClass
    public static void beforeClass() {
        System.out.println("@BeforeClass: CalculatorTest — один раз перед усіма тестами");
    }

    @AfterClass
    public static void afterClass() {
        System.out.println("@AfterClass: виконано тестів — " + testsRun);
    }

    @Before
    public void setUp() {
        calculator = new Calculator();
        System.out.println("  @Before: новий Calculator");
    }

    @After
    public void tearDown() {
        testsRun++;
        calculator = null;
        System.out.println("  @After: тест завершено");
    }

    @Test
    public void addReturnsSum() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(2, -3));
    }

    @Test
    public void subtractCanGiveNegativeResult() {
        assertEquals(-7, calculator.subtract(3, 10));
    }

    @Test
    public void divideReturnsIntegerPart() {
        assertEquals(3, calculator.divide(10, 3));
    }

    @Test(expected = ArithmeticException.class)
    public void divideByZeroThrowsException() {
        calculator.divide(1, 0);
    }

    @Test(expected = ArithmeticException.class)
    public void multiplyOverflowThrowsException() {
        calculator.multiply(Integer.MAX_VALUE, 2);
    }

    @Test
    public void sqrtOfPositiveNumber() {
        assertEquals(3.0, calculator.sqrt(9), 1e-9);
    }

    @Test
    public void sqrtOfNegativeNumberFails() {
        try {
            calculator.sqrt(-4);
            fail("Очікувався IllegalArgumentException для від'ємного числа");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("від'ємного"));
        }
    }

    @Test
    public void isPrimeRecognizesPrimesAndComposites() {
        assertTrue(calculator.isPrime(97));
        assertFalse(calculator.isPrime(91));
        assertFalse(calculator.isPrime(1));
    }

    @Test(timeout = 500)
    public void isPrimeForLargeNumberIsFast() {
        assertTrue(calculator.isPrime(Integer.MAX_VALUE));
    }

    @Test
    public void averageOfEmptyArrayIsNull() {
        assertNull(calculator.average());
        assertNotNull(calculator.average(1, 2));
        assertEquals(1.5, calculator.average(1, 2), 1e-9);
    }

    @Test
    public void factorialWithAssertJ() {
        assertThat(calculator.factorial(0)).isEqualTo(1L);
        assertThat(calculator.factorial(20)).isEqualTo(2_432_902_008_176_640_000L);
        assertThatThrownBy(() -> calculator.factorial(21))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0..20");
    }

    @Ignore("Кешування результатів factorial ще не реалізовано")
    @Test
    public void factorialResultsAreCached() {
        fail("Тест не має виконуватися");
    }
}
