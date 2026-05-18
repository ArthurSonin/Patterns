package creational.abstract_factory;

public record Furniture(Сhairr chair, Table table) {

    public static class FactoryMaker {

        public static FurnitureFactory makeFactory(FurnitureType type) {
            return switch (type) {
                case STONE -> new StoneSet();
                case WOODEN -> new WoodenSet();
                case GOLD -> new GoldSet();
                default -> throw new IllegalArgumentException("Unknown furniture type: " + type);
            };
        }
    }
       
    
}
