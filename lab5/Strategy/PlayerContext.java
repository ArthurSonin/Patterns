package Strategy;

public class PlayerContext {
    private Strategy strategy;

    // Метод для встановлення або зміни стратегії
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void action() {
        if (strategy == null) {
            System.out.println("Персонаж розгублений і нічого не робить!");
        } else {
            strategy.execute();
        }
    }
}
