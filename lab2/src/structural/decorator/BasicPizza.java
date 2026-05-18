package structural.decorator;

public class BasicPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Базова піца";
    }

    @Override
    public double getCost() {
        return 100.0; // Базова ціна
    }
}
