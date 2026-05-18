import structural.adapter.GameEngine;
import structural.adapter.Movable;
import structural.adapter.Wizard;
import structural.adapter.WizardAdapter;
import structural.bridge.AudioDevice;
import structural.bridge.BluetoothConnection;
import structural.bridge.ConnectionType;
import structural.bridge.Headphones;
import structural.bridge.Speaker;
import structural.bridge.WiredConnection;
import structural.composite.Orc;
import structural.composite.Squad;
import structural.composite.Unit;
import structural.decorator.BasicPizza;
import structural.decorator.CheeseDecorator;
import structural.decorator.Pizza;
import structural.decorator.SalamiDecorator;
import structural.facade.SmartHomeFacade;
import structural.flyweight.*;
import structural.proxy.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("----------Adapter begin---------");
        Wizard wizard = new Wizard();
        Movable wizardAdapter = new WizardAdapter(wizard);
        GameEngine gameEngine = new GameEngine(wizardAdapter);
        gameEngine.startMoving();
        System.out.println("----------Adapter end---------\n");

        System.out.println("----------Bridge begin---------");
        ConnectionType bluetooth = new BluetoothConnection();
        ConnectionType wired = new WiredConnection();

        AudioDevice airpods = new Headphones(bluetooth);
        
        AudioDevice homeSpeaker = new Speaker(wired);

        System.out.println("--- Testing Headphones ---");
        airpods.powerOn();
        airpods.playMusic();

        System.out.println("\n--- Testing Speaker ---");
        homeSpeaker.powerOn();
        homeSpeaker.playMusic();

        System.out.println("\n--- Testing Wired Headphones ---");
        AudioDevice studioHeadphones = new Headphones(wired);
        studioHeadphones.powerOn();
        studioHeadphones.playMusic();
        System.out.println("----------Bridge end---------\n");

        System.out.println("\n----------Composite begin---------");
        
        Unit orc1 = new Orc("Гаррош");
        Unit orc2 = new Orc("Тралл");
        Unit orc3 = new Orc("Ґул'дан");

        Squad firstSquad = new Squad("Авангард");
        firstSquad.addUnit(orc1);
        firstSquad.addUnit(orc2);

        Squad massiveLegion = new Squad("Залізна Орда");
        
        massiveLegion.addUnit(firstSquad);

        massiveLegion.addUnit(orc3);

        System.out.println("Генерал віддає наказ всьому Легіону...");
        
        massiveLegion.attack("Замок людей");
        
        System.out.println("----------Composite end---------\n");

        System.out.println("----------Decorator begin---------");
        Pizza myPizza = new BasicPizza();

        myPizza = new SalamiDecorator(myPizza);

        myPizza = new CheeseDecorator(myPizza);

        System.out.println("Замовлення: " + myPizza.getDescription());
        System.out.println("Загальна вартість: " + myPizza.getCost() + " грн");
        System.out.println("----------Decorator end---------\n");

        System.out.println("----------Facade begin---------");
        SmartHomeFacade home = new SmartHomeFacade();
        
        // Користувач тисне одну кнопку
        home.arriveHome();
        
        // Користувач хоче подивитися кіно
        home.watchMovie("Interstellar");
        
        // Користувач іде на навчання
        home.leaveHome();

        System.out.println("----------Facade end---------\n");

        System.out.println("----------Flyweight begin---------");
        Unitt p1 = UnitFactory.getSoldier("Піхотинець");
        p1.render(10, 10);

        Unitt p2 = UnitFactory.getSoldier("Піхотинець");
        p2.render(20, 50);

        Unitt p3 = UnitFactory.getSoldier("Піхотинець");
        p3.render(100, 200);

        Unitt a1 = UnitFactory.getSoldier("Лучник");
        a1.render(50, 50);

        Unitt k1 = UnitFactory.getSoldier("Вершник");
        k1.render(0, 0);
        
        System.out.println("\nПеревірка: p1 та p3 — це один і той самий об'єкт в пам'яті? " + (p1 == p3));

        System.out.println("----------Flyweight end---------\n");

        System.out.println("----------Proxy begin---------");

        // Створюємо реальний рахунок
        BankAccount realAccount = new BankAccount(5000.0);

        // Клієнт взаємодіє з банкоматом
        Bank atm = new ATMProxy(realAccount);

        System.out.println("--- Спроба 1: Невірний ПІН ---");
        // Намагаємося зняти гроші з невірним ПІН-кодом
        atm.withdraw("9999", 1000.0);

        System.out.println("\n--- Спроба 2: Перевірка балансу з вірним ПІН ---");
        // Намагаємося перевірити баланс з вірним ПІН-кодом
        double balance = atm.getBalance("1234");
        if (balance != -1) {
            System.out.println("Поточний баланс: " + balance + " грн.");
        }

        System.out.println("\n--- Спроба 3: Успішне зняття ---");
        // Намагаємося зняти гроші з вірним ПІН-кодом
        atm.withdraw("1234", 1500.0);

        System.out.println("----------Proxy end---------\n");
    }
}
