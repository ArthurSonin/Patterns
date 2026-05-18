package dagger;
import javax.inject.Inject;

public class Processor {
    final private Cooler cooler;

    @Inject
    public Processor(Cooler cooler) {
        this.cooler = cooler;
    }

    public void work() {
    System.out.println("Процесор працює. Статус кулера: " + cooler.getClass().getSimpleName());
    }
}