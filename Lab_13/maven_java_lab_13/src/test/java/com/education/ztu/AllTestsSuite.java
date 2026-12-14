package com.education.ztu;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * Завдання 3: набір, що запускає всі тестові класи лабораторної.
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({
        CalculatorTest.class,
        ProductTest.class,
        RulesTest.class,
        FactorialParameterizedTest.class,
        ProductValidationTest.class,
        ProductServiceMockTest.class,
        ProductServiceSpyTest.class
})
public class AllTestsSuite {
}
