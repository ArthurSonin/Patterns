package creational.builder;

public enum Sauces {
    
    KETCHUP, MAYONNAISE, BARBECUE;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
    
}
