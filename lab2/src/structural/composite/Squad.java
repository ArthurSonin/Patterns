package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Squad implements Unit {
    private final String squadName;
    private final List<Unit> units = new ArrayList<>();

    public Squad(String squadName) {
        this.squadName = squadName;
    }

    public void addUnit(Unit unit) {
        units.add(unit);
    }

    public void removeUnit(Unit unit) {
        units.remove(unit);
    }

    @Override
    public void attack(String target) {
        System.out.println("\n--- Наказ для групи [" + squadName + "]: Атакувати " + target + "! ---");
        for (Unit unit : units) {
            unit.attack(target);
        }
    }

    @Override
    public void stop() {
        System.out.println("\n--- Група [" + squadName + "] отримала наказ зупинитися ---");
        for (Unit unit : units) {
            unit.stop();
        }
    }
}
