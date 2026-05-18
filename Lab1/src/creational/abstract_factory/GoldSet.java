package creational.abstract_factory;

public class GoldSet implements FurnitureFactory {

    @Override
    public Сhairr createChair() {
        return new GoldChair();
    }

    @Override
    public Table createTable() {
        return new GoldTable();
    } 
}
