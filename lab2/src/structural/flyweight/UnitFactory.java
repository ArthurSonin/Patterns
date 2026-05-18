package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class UnitFactory {
    private static final Map<String, Unitt> units = new HashMap<>();

    public static Unitt getSoldier(String type) {
        Unitt unit = units.get(type);

        if (unit == null) {
            // Створюємо тип лише один раз
            switch (type) {
                case "Піхотинець" -> unit = new Soldier("Піхотинець", 10, "infantry_skin.png");
                case "Лучник" -> unit = new Soldier("Лучник", 5, "archer_skin.png");
                case "Вершник" -> unit = new Soldier("Вершник", 20, "knight_skin.png");
            }
            units.put(type, unit);
        }
        return unit;
    }
}
