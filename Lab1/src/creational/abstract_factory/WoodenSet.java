package creational.abstract_factory;

public class WoodenSet implements FurnitureFactory {

    @Override
    public Сhairr createChair() {
        return new WoodenChair();
    }

    @Override
    public Table createTable() {
        return new WoodenTable();
    }   
}
