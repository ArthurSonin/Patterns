package creational.builder;

public enum Degree_of_roasting {
    
    MEDIUM, WELL_DONE;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
    
}
