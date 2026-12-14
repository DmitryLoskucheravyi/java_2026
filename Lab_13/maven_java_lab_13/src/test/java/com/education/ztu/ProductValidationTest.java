package com.education.ztu;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Завдання 3: параметризація бібліотекою JUnitParams.
 */
@RunWith(JUnitParamsRunner.class)
public class ProductValidationTest {

    @Test
    @Parameters({
            "Ноутбук, 32999.99, 3, 98999.97",
            "Мишка,   799.00,   0, 0.00",
            "Кабель,  149.50,  10, 1495.00"
    })
    public void validProductHasCorrectTotalCost(String name, String price, int quantity, String total) {
        Product product = new Product(1, name, price, quantity);
        assertThat(product.totalCost()).isEqualByComparingTo(new BigDecimal(total));
    }

    @Test(expected = IllegalArgumentException.class)
    @Parameters(method = "invalidProducts")
    public void invalidProductIsRejected(String name, String price, int quantity) {
        new Product(1, name, price, quantity);
    }

    @SuppressWarnings("unused")
    private Object[] invalidProducts() {
        return new Object[]{
                new Object[]{"", "100", 1},
                new Object[]{"Монітор", "-1", 1},
                new Object[]{"Монітор", "100", -5}
        };
    }
}
