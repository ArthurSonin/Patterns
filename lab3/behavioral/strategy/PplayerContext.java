package behavioral.strategy;

public class PplayerContext {
    private Strategy strategy;

    // Дозволяє змінювати стратегію на льоту
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void action() {
        if (strategy == null) {
            System.out.println("Персонаж не знає, що робити! Оберіть зброю.");
        } else {
            strategy.execute();
        }
    }
}
