package creational.builder;

public enum Bun {
    RYE, WHEAT, SESAME;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
    
}
