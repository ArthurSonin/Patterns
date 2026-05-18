package behavioral.strategy;

public class DefenceWithShield implements Strategy {
    @Override
    public void execute() {
        System.out.println("Персонаж піднімає щит! Урон заблоковано.");
    }
}