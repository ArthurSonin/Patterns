package Decorator;

import java.util.function.UnaryOperator;

public class PizzaDecorators {

    // Декоратор для сиру
    public static UnaryOperator<Pizza> withCheese() {
        return pizza -> new Pizza() {
            @Override
            public String getDescription() {
                return pizza.getDescription() + ", Додано сир";
            }

            @Override
            public double getCost() {
                return pizza.getCost() + 25.0;
            }
        };
    }

    // Декоратор для салямі
    public static UnaryOperator<Pizza> withSalami() {
        return pizza -> new Pizza() {
            @Override
            public String getDescription() {
                return pizza.getDescription() + ", салямі";
            }

            @Override
            public double getCost() {
                return pizza.getCost() + 40.0;
            }
        };
    }
}