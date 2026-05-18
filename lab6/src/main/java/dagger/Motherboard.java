package dagger;
import javax.inject.Inject;

public class Motherboard {
    final private Processor processor;
    final private RAM ram;

    @Inject
    public Motherboard(Processor processor, RAM ram) {
        this.processor = processor;
        this.ram = ram;
    }

    public void init() {
        System.out.println("Материнська плата ініціалізована. " + ram.getClass().getSimpleName() + " готова.");
        processor.work();
    }
}
