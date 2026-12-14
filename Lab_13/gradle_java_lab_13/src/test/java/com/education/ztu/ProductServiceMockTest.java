package com.education.ztu;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.fail;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.anyInt;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.atMost;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/**
 * Завдання 4: ProductService із замоканим ProductRepository.
 */
@RunWith(MockitoJUnitRunner.class)
public class ProductServiceMockTest {

    @Mock
    private ProductRepository repository;

    /** Mockito створює сервіс і передає мок у конструктор. */
    @InjectMocks
    private ProductService service;

    @Captor
    private ArgumentCaptor<Product> productCaptor;

    private final Product laptop = new Product(1, "Ноутбук", "30000.00", 3);
    private final Product mouse = new Product(2, "Мишка", "800.00", 0);
    private final Product cable = new Product(3, "Кабель", "150.00", 0);

    @Test
    public void getProductReturnsValueFromRepository() {
        when(repository.findById(1)).thenReturn(laptop);

        assertSame(laptop, service.getProduct(1));
        verify(repository, times(1)).findById(1);
    }

    @Test(expected = ProductNotFoundException.class)
    public void getProductThrowsWhenRepositoryReturnsNull() {
        when(repository.findById(anyInt())).thenReturn(null);
        service.getProduct(99);
    }

    @Test
    public void repositoryExceptionIsPropagated() {
        when(repository.findAll()).thenThrow(new IllegalStateException("База даних недоступна"));

        assertThatThrownBy(() -> service.totalValue())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("База даних недоступна");
    }

    @Test
    public void addProductPassesProductToRepository() {
        when(repository.save(any(Product.class))).thenReturn(laptop);

        service.addProduct(new Product(0, "Ноутбук", "30000.00", 3));

        verify(repository).save(productCaptor.capture());
        Product captured = productCaptor.getValue();
        assertEquals("Ноутбук", captured.getName());
        assertEquals(0, captured.getId());
    }

    @Test
    public void productWithZeroPriceIsNeverSaved() {
        try {
            service.addProduct(new Product(0, "Подарунок", "0", 1));
            fail("Очікувався IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            verify(repository, never()).save(any(Product.class));
        }
    }

    @Test
    public void applyDiscountSavesNewPrice() {
        when(repository.findById(1)).thenReturn(laptop.copy());
        when(repository.save(any(Product.class))).then(returnsFirstArg());

        Product result = service.applyDiscount(1, 15);

        verify(repository).save(productCaptor.capture());
        assertThat(productCaptor.getValue().getPrice()).isEqualByComparingTo("25500.00");
        assertSame(productCaptor.getValue(), result);
    }

    @Test
    public void removeOutOfStockDeletesOnlyEmptyProducts() {
        when(repository.findAll()).thenReturn(Arrays.asList(laptop, mouse, cable));
        when(repository.delete(anyInt())).thenReturn(true);

        assertEquals(2, service.removeOutOfStock());

        verify(repository, atLeastOnce()).findAll();
        verify(repository, atMost(1)).findAll();
        verify(repository, times(2)).delete(anyInt());
        verify(repository, never()).delete(laptop.getId());
        verifyNoMoreInteractions(repository);
    }

    @Test
    public void consecutiveCallsAndAtLeast() {
        // перший виклик повертає товари, наступні — порожній список
        when(repository.findAll())
                .thenReturn(Arrays.asList(laptop, mouse))
                .thenReturn(Collections.<Product>emptyList());

        assertThat(service.totalValue()).isEqualByComparingTo(new BigDecimal("90000.00"));
        assertThat(service.totalValue()).isEqualByComparingTo(BigDecimal.ZERO);
        assertNull(service.findCheapest());

        verify(repository, atLeast(2)).findAll();
        verify(repository, times(3)).findAll();
    }
}
