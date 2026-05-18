package behavioral.memento;

public class Originator {
    private String state;

    public void setState(String state) {
        System.out.println("Originator: Встановлюю стан на -> " + state);
        this.state = state;
    }

    public String getState() {
        return state;
    }

    // Створення знімка
    public Memento saveStateToMemento() {
        System.out.println("Originator: Зберігаю стан у Memento...");
        return new Memento(state);
    }

    // Відновлення зі знімка
    public void getStateFromMemento(Memento memento) {
        state = memento.getState();
        System.out.println("Originator: Стан відновлено до -> " + state);
    }
}
