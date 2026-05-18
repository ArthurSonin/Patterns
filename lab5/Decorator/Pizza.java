package Decorator;

public interface Pizza {
    String getDescription();
    double getCost();

    // Статичний метод для створення базової піци
    static Pizza create() {
        return new BasicPizza();
    }
}