package behavioral.state;

public class LockedState implements State {
    @Override
    public void doAction(PlayerContext context) {
        System.out.println("Плеєр заблоковано. Натискання Play знімає блок...");
        context.setState(new PlayingState());
    }

    @Override
    public String toString() {
        return "Стан: Заблоковано";
    }
}