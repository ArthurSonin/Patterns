package creational.abstract_factory;

public class StoneTable implements Table {

    private static final String DESCRIPTION = "This is the stone table!";
    
    @Override
    public String description() {
        return DESCRIPTION;
    }
    
}
