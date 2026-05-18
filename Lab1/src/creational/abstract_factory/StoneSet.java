package creational.abstract_factory;

public class StoneSet implements FurnitureFactory {

    @Override
    public Сhairr createChair() {
        return new StoneChair();
    }

    @Override
    public Table createTable() {
        return new StoneTable();
    }   
}
