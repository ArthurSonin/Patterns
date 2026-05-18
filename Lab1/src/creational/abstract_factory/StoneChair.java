package creational.abstract_factory;

public class StoneChair implements Сhairr {

    private static final String DESCRIPTION = "This is the stone chair!";
    
    @Override
    public String description() {
        return DESCRIPTION;
    }  
}
