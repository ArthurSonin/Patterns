package creational.abstract_factory;

public class GoldChair implements Сhairr {

    private static final String DESCRIPTION = "This is the gold chair!";
    
    @Override
    public String description() {
        return DESCRIPTION;
    }    
}
