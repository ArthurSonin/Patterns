package structural.composite;

public class Orc implements Unit {
    private final String name;

    public Orc(String name) {
        this.name = name;
    }

    @Override
    public void attack(String target) {
        System.out.println("Орк " + name + " біжить атакувати " + target + "!");
    }

    @Override
    public void stop() {
        System.out.println("Орк " + name + " зупинився.");
    }
}
