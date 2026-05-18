package creational.abstract_factory;

public class WoodenChair implements Сhairr {

    private static final String DESCRIPTION = "This is the wooden chair!";
    
    @Override
    public String description() {
        return DESCRIPTION;
    }
}
