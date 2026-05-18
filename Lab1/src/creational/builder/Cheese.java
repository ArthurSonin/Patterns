package creational.builder;

public enum Cheese {

    CHEDDAR, MOZZARELLA, WITHOUT;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
    
}
