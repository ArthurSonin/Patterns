package structural.decorator;

public class SalamiDecorator implements Pizza {
    private final Pizza tempPizza;

    public SalamiDecorator(Pizza newPizza) {
        this.tempPizza = newPizza;
    }

    @Override
    public String getDescription() {
        return tempPizza.getDescription() + ", салямі";
    }

    @Override
    public double getCost() {
        return tempPizza.getCost() + 40.0; // Додаємо ціну салямі
    }
}
