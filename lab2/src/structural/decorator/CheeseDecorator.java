package structural.decorator;

public class CheeseDecorator implements Pizza {
    private final Pizza tempPizza;

    public CheeseDecorator(Pizza newPizza) {
        this.tempPizza = newPizza;
    }

    @Override
    public String getDescription() {
        return tempPizza.getDescription() + ", Додано сир";
    }

    @Override
    public double getCost() {
        return tempPizza.getCost() + 25.0; // Додаємо ціну сиру
    }
}
