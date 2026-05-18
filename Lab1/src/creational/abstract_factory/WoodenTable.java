package creational.abstract_factory;

public class WoodenTable implements Table {

    private static final String DESCRIPTION = "This is the wooden table!";
    
   @Override
    public String description() {
        return DESCRIPTION;
    } 
}
