package structural.facade;

public class SmartHomeFacade {

    private final Light light = new Light();
    private final AirConditioner ac = new AirConditioner();
    private final TV tv = new TV();
    private final SecuritySystem security = new SecuritySystem();

    // Сценарій "Я вдома"
    public void arriveHome() {
        System.out.println("\n--- Сценарій: Повернення додому ---");
        security.disarm();
        light.turnOn();
        ac.setTemperature(22);
    }

    // Сценарій "Кінотеатр"
    public void watchMovie(String movie) {
        System.out.println("\n--- Сценарій: Перегляд кіно ---");
        light.turnOff();
        tv.playMovie(movie);
    }

    // Сценарій "Я йду"
    public void leaveHome() {
        System.out.println("\n--- Сценарій: Вихід з дому ---");
        tv.turnOff();
        ac.stop();
        light.turnOff();
        security.arm();
    }  
}
