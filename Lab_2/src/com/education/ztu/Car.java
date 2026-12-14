package com.education.ztu;

/**
 * Автомобіль з двигуном.
 */
public class Car {

    private String brand;
    private final Engine engine;
    private int mileage;

    public Car(String brand) {
        this.brand = brand;
        this.engine = new Engine();
    }

    public boolean engineIsRunning() {
        return engine.isEngineWorks();
    }

    /** Власний метод: поїздка можлива лише із запущеним двигуном. */
    public void drive(String message) {
        if (!engine.isEngineWorks()) {
            System.out.println(brand + ": спочатку потрібно запустити двигун!");
            return;
        }
        mileage += 10;
        System.out.println(message + " на " + brand + " (пробіг: " + mileage + " км)");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Engine getEngine() {
        return engine;
    }

    public int getMileage() {
        return mileage;
    }

    /**
     * Внутрішній клас: двигун має доступ до полів автомобіля (brand).
     */
    public class Engine {

        private boolean engineWorks;

        public void startEngine() {
            if (engineWorks) {
                System.out.println("Двигун " + brand + " вже працює");
                return;
            }
            engineWorks = true;
            System.out.println("Двигун " + brand + " запущено");
        }

        public void stopEngine() {
            if (!engineWorks) {
                System.out.println("Двигун " + brand + " вже зупинено");
                return;
            }
            engineWorks = false;
            System.out.println("Двигун " + brand + " зупинено");
        }

        public boolean isEngineWorks() {
            return engineWorks;
        }
    }
}
