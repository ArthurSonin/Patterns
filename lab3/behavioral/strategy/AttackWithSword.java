package behavioral.strategy;

public class AttackWithSword implements Strategy {
    @Override
    public void execute() {
        System.out.println("Персонаж завдає удару мечем! -15 HP");
    }
}
