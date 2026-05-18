package creational.builder;

public enum Cutlet {
    
    BEEF, CHICKEN, VEGAN;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
    
}
