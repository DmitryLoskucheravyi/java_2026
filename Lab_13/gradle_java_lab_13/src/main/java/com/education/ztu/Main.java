package com.education.ztu;

/**
 * Демонстрація коду, який покривається тестами.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("10 / 3 = " + calc.divide(10, 3));
        System.out.println("5! = " + calc.factorial(5));
        System.out.println("average() = " + calc.average());

        ProductService service = new ProductService(new InMemoryProductRepository());
        service.addProduct(new Product(0, "Ноутбук", "32999.99", 3));
        service.addProduct(new Product(0, "Мишка", "799.00", 0));
        service.addProduct(new Product(0, "Монітор", "8499.50", 5));
        System.out.println("Загальна вартість: " + service.totalValue());
        System.out.println("Найдешевший: " + service.findCheapest());
        System.out.println("Знижка 10% на id=1: " + service.applyDiscount(1, 10));
        System.out.println("Видалено відсутніх: " + service.removeOutOfStock());
    }
}
