package structural.adapter;

public class GameEngine {
    private final Movable movable;

    public GameEngine(Movable movable) {
        this.movable = movable;
    }

    public void startMoving() {
        movable.move();
    }   
}
