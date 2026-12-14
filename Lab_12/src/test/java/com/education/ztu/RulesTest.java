package com.education.ztu;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;
import org.junit.rules.ExpectedException;
import org.junit.rules.TemporaryFolder;
import org.junit.rules.TestName;
import org.junit.rules.Timeout;
import org.junit.rules.Verifier;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Завдання 3: правила (Rules) JUnit 4.
 */
public class RulesTest {

    /** Тимчасова папка створюється перед кожним тестом і видаляється після нього. */
    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    @Rule
    public TestName testName = new TestName();

    /** Обмеження часу для кожного тесту класу. */
    @Rule
    public Timeout timeout = Timeout.seconds(2);

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    private final InMemoryProductRepository repository = new InMemoryProductRepository();

    /** Після кожного тесту перевіряє, що в сховищі немає товарів без id. */
    @Rule
    public Verifier repositoryVerifier = new Verifier() {
        @Override
        protected void verify() {
            for (Product p : repository.findAll()) {
                assertTrue("товар без id у сховищі: " + p, p.getId() > 0);
            }
            System.out.println("  Verifier: сховище коректне (" + repository.findAll().size() + " товар(и))");
        }
    };

    private final ProductFileStorage storage = new ProductFileStorage();

    @Before
    public void printName() {
        System.out.println("▶ " + testName.getMethodName());
    }

    @Test
    public void writeAndReadCsvInTemporaryFolder() throws IOException {
        File csv = folder.newFile("products.csv");
        List<Product> products = Arrays.asList(
                new Product(1, "Ноутбук", "32999.99", 3),
                new Product(2, "Мишка", "799.00", 0));

        storage.write(csv.toPath(), products);

        System.out.println("  файл: " + csv.getAbsolutePath());
        assertEquals(3, Files.readAllLines(csv.toPath()).size());
        assertEquals(products, storage.read(csv.toPath()));
    }

    @Test
    public void readMissingFileThrowsException() throws IOException {
        Path missing = folder.getRoot().toPath().resolve("missing.csv");
        thrown.expect(NoSuchFileException.class);
        storage.read(missing);
    }

    @Test
    public void readBrokenCsvThrowsExceptionWithMessage() throws IOException {
        Path csv = folder.newFile("broken.csv").toPath();
        Files.write(csv, Arrays.asList("id;name;price;quantity", "1;Ноутбук;100"), StandardCharsets.UTF_8);

        thrown.expect(IOException.class);
        thrown.expectMessage("Некоректний рядок CSV");
        storage.read(csv);
    }

    @Test
    public void testNameRuleKnowsCurrentMethod() {
        assertEquals("testNameRuleKnowsCurrentMethod", testName.getMethodName());
    }

    @Test
    public void errorCollectorReportsAllFailuresAtOnce() {
        Calculator calculator = new Calculator();
        int[] primes = {2, 3, 5, 7, 11, 13, 7919};
        for (int p : primes) {
            // на відміну від assert-а, перевірка не зупиняє тест після першої помилки
            collector.checkThat("isPrime(" + p + ")", calculator.isPrime(p), is(true));
        }
        collector.checkThat(calculator.isPrime(7917), is(false));
    }

    @Test
    public void manyOperationsFitIntoTimeout() {
        ProductService service = new ProductService(repository);
        for (int i = 1; i <= 1000; i++) {
            service.addProduct(new Product(0, "Товар " + i, "10.00", i % 3));
        }
        assertEquals(333, service.removeOutOfStock());
        assertEquals(667, repository.findAll().size());
    }
}
