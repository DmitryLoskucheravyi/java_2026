package com.education.ztu;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.runners.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Завдання 4: шпигуни (@Spy), doReturn та статичні методи mock()/spy().
 */
@RunWith(MockitoJUnitRunner.class)
public class ProductServiceSpyTest {

    /** Шпигун над справжнім сховищем: методи виконуються по-справжньому, але виклики записуються. */
    @Spy
    private InMemoryProductRepository repository = new InMemoryProductRepository();

    @InjectMocks
    private ProductService service;

    @Test
    public void spyCallsRealMethods() {
        service.addProduct(new Product(0, "Ноутбук", "30000.00", 3));
        service.addProduct(new Product(0, "Мишка", "800.00", 10));

        assertNotNull(repository.findById(2));
        assertEquals(2, repository.findAll().size());
        verify(repository, times(2)).save(any(Product.class));
    }

    @Test
    public void doReturnReplacesOnlyOneMethodOfSpy() {
        service.addProduct(new Product(0, "Ноутбук", "30000.00", 3));
        doReturn(Collections.emptyList()).when(repository).findAll();

        assertNull(service.findCheapest());
        assertNotNull(repository.findById(1)); // інші методи лишаються справжніми
    }

    /** when(spy.method()) викликає справжній метод ще під час стабінгу. */
    @Test(expected = IndexOutOfBoundsException.class)
    public void whenOnSpyCallsRealMethod() {
        List<String> names = spy(new ArrayList<String>());
        when(names.get(0)).thenReturn("Ноутбук"); // справжній get(0) на порожньому списку
    }

    @Test
    public void doReturnOnSpyDoesNotCallRealMethod() {
        List<String> names = spy(new ArrayList<String>());
        doReturn("Ноутбук").when(names).get(0);

        assertEquals("Ноутбук", names.get(0));
        assertEquals(0, names.size());
    }

    @Test
    public void staticMockMethodInsteadOfAnnotation() {
        ProductRepository mockRepository = mock(ProductRepository.class);
        ProductService manualService = new ProductService(mockRepository);
        Product laptop = new Product(1, "Ноутбук", "30000.00", 3);
        when(mockRepository.findById(1)).thenReturn(laptop);

        assertEquals("Ноутбук", manualService.getProduct(1).getName());
        Mockito.verify(mockRepository).findById(1);
    }
}
