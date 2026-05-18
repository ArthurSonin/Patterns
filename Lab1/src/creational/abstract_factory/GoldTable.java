package creational.abstract_factory;

public class GoldTable implements Table {

    private static final String DESCRIPTION = "This is the gold table!";
    
    @Override
    public String description() {
        return DESCRIPTION;
    }  
 
}
