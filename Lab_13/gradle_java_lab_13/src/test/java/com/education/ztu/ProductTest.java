package com.education.ztu;

import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

/**
 * Завдання 3: тести класу Product і реального сховища InMemoryProductRepository.
 */
public class ProductTest {

    private Product laptop;
    private InMemoryProductRepository repository;

    @Before
    public void setUp() {
        laptop = new Product(0, "Ноутбук", "32999.99", 3);
        repository = new InMemoryProductRepository();
    }

    @Test
    public void copyIsEqualButNotSameObject() {
        Product copy = laptop.copy();
        assertNotSame(laptop, copy);
        assertEquals(laptop, copy);
    }

    @Test
    public void repositoryReturnsSameInstance() {
        Product saved = repository.save(laptop);
        assertSame(laptop, saved);
        assertSame(laptop, repository.findById(saved.getId()));
    }

    @Test
    public void findByUnknownIdReturnsNull() {
        assertNull(repository.findById(42));
    }

    @Test
    public void totalCostAndStock() {
        assertEquals(new BigDecimal("98999.97"), laptop.totalCost());
        assertTrue(laptop.isInStock());
        laptop.setQuantity(0);
        assertFalse(laptop.isInStock());
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativePriceIsRejected() {
        new Product(1, "Кабель", "-10", 1);
    }

    @Test
    public void repositoryGeneratesIdsWithAssertJ() {
        repository.save(laptop);
        repository.save(new Product(0, "Мишка", "799", 10));
        assertThat(repository.findAll())
                .hasSize(2)
                .extracting(Product::getId)
                .containsExactly(1, 2);
        assertThat(repository.delete(1)).isTrue();
        assertThat(repository.delete(1)).isFalse();
    }
}
