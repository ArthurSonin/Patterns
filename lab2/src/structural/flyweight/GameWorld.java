package structural.flyweight;

public class GameWorld {
    public static void main(String[] args) {
        // Ми хочемо створити армію з 5 солдатів
        String[] typesToCreate = {"Піхотинець", "Піхотинець", "Лучник", "Піхотинець", "Вершник"};
        
        for (int i = 0; i < typesToCreate.length; i++) {
            // Отримуємо "легковаговик" з фабрики
            Unitt unit = UnitFactory.getSoldier(typesToCreate[i]);
            
            // Малюємо його в різних координатах
            unit.render(i * 10, i * 20); 
        }
    }
}
