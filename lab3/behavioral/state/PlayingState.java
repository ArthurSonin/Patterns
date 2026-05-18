package behavioral.state;

public class PlayingState implements State {
    @Override
    public void doAction(PlayerContext context) {
        System.out.println("Плеєр у стані програвання. Натискання Play становить музику на паузу...");
        context.setState(new LockedState()); // Наприклад, перемикаємо на інший стан
    }

    @Override
    public String toString() {
        return "Стан: Програвання";
    }
}