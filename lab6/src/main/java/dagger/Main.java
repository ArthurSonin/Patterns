package dagger;

public class Main {
    public static void main(String[] args) {
        // DaggerComputerComponent з'явиться ПІСЛЯ того, як ви натиснете Build -> Rebuild Project
        ComputerComponent component = DaggerComputerComponent.create();
        component.getComputer().start();
    }
}
