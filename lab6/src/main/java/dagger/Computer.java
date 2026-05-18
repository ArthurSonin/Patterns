package dagger;
import javax.inject.Inject;

public class Computer {
    final private Motherboard motherboard;
    final private Storage storage;
    final private PowerSupply powerSupply;

    @Inject
    public Computer(Motherboard motherboard, Storage storage, PowerSupply powerSupply) {
        this.motherboard = motherboard;
        this.storage = storage;
        this.powerSupply = powerSupply;
    }

    public void start() {
        System.out.println("Комп'ютер запускається...");
        System.out.println("Завантаження даних з " + storage.getClass().getSimpleName());
        System.out.println("Живлення: " + powerSupply.getClass().getSimpleName());
        motherboard.init();
    }
}
