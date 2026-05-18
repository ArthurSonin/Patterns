import behavioral.chainOfResponsibility.*;
import behavioral.command.Command;
import behavioral.command.Light;
import behavioral.command.RemoteControl;
import behavioral.command.TurnOffCommand;
import behavioral.command.TurnOnCommand;
import behavioral.iterator.*;
import behavioral.mediator.*;
import behavioral.memento.*;
import behavioral.odserver.*;
import behavioral.state.*;
import behavioral.strategy.*;
import behavioral.templatemethod.*;
import behavioral.visitor.*;


public class Main {
private static Logger getChainOfLoggers() {
        Logger errorLogger = new ErrorLogger(Logger.ERROR);
        Logger fileLogger = new FileLogger(Logger.DEBUG);
        Logger consoleLogger = new ConsoleLogger(Logger.INFO);

        // Будуємо ланцюжок: Error -> File -> Console
        errorLogger.setNextLogger(fileLogger);
        fileLogger.setNextLogger(consoleLogger);

        return errorLogger;
    }
public static void main(String[] args) {
    System.out.println("----------Mediator begin---------");
    ChatMediator mediator = new ChatMediatorImpl();

    User user1 = new UserImpl(mediator, "Олексій");
    User user2 = new UserImpl(mediator, "Марія");
    User user3 = new UserImpl(mediator, "Іван");
    User user4 = new UserImpl(mediator, "Олена");

    mediator.addUser(user1);
    mediator.addUser(user2);
    mediator.addUser(user3);
    mediator.addUser(user4);

    user1.send("Привіт усім!");
    System.out.println("----------Mediator end---------\n");

    System.out.println("----------Memento begin---------");
    Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        // Змінюємо стани та зберігаємо їх
        originator.setState("Стан #1 (Початок)");
        originator.setState("Стан #2 (Редагування)");
        caretaker.add(originator.saveStateToMemento()); // Зберегли Стан #2

        originator.setState("Стан #3 (Остання правка)");
        caretaker.add(originator.saveStateToMemento()); // Зберегли Стан #3

        originator.setState("Стан #4 (Помилковий)");

        System.out.println("\n--- Процес відкату ---");
        
        // Відкочуємося до першого збереженого стану (Стан #2)
        originator.getStateFromMemento(caretaker.get(0));
        
        // Відкочуємося до другого збереженого стану (Стан #3)
        originator.getStateFromMemento(caretaker.get(1));
        System.out.println("----------Memento end---------\n");

        System.out.println("----------Observer begin---------");
        NewsAgency agency = new NewsAgency();

        NewsChannel bbc = new NewsChannel("BBC");
        NewsChannel cnn = new NewsChannel("CNN");
        NewsChannel tsn = new NewsChannel("TSN");

        // Підписуємо канали
        agency.registerObserver(bbc);
        agency.registerObserver(cnn);
        agency.registerObserver(tsn);

        // Перша розсилка
        agency.setNews("Курс біткоїна знову зріс!");

        System.out.println("--- Один канал відписався ---");
        agency.removeObserver(cnn);

        // Друга розсилка
        agency.setNews("Вийшла нова версія Java!");
        System.out.println("----------Observer end---------\n");

        System.out.println("----------State begin---------");
        PlayerContext player = new PlayerContext();

        // Починаємо зі стану заблоковано
        LockedState startState = new LockedState();
        player.setState(startState);
        System.out.println(player.getState().toString());

        // Виконуємо дію (вона змінить стан всередині)
        player.play();
        System.out.println(player.getState().toString());

        // Виконуємо дію знову (поведінка вже інша)
        player.play();
        System.out.println(player.getState().toString());
        System.out.println("----------State end---------");

        System.out.println("\n----------Strategy begin---------");
        PplayerContext pplayer = new PplayerContext();

        // Екіпіруємо меч
        System.out.println("--- Беремо меч ---");
        pplayer.setStrategy(new AttackWithSword());
        pplayer.action();

        // Міняємо тактику на захист прямо під час виконання
        System.out.println("\n--- Бачимо атаку ворога ---");
        pplayer.setStrategy(new DefenceWithShield());
        pplayer.action();
        System.out.println("----------Strategy end---------");

        System.out.println("\n----------Template Method begin---------");
        BeverageTemplate tea = new Tea();
        BeverageTemplate coffee = new Coffee();

        System.out.println("--- Готуємо чай ---");
        tea.prepareRecipe();

        System.out.println("\n--- Готуємо каву ---");
        coffee.prepareRecipe();
        System.out.println("----------Template Method end---------");

        System.out.println("\n----------Visitor begin---------");
        ComputerPart keyboard = new Keyboard();
        ComputerPart monitor = new Monitor();

        ComputerPartVisitor displayVisitor = new ComputerPartDisplayVisitor();

        // Елементи «приймають» відвідувача
        keyboard.accept(displayVisitor);
        monitor.accept(displayVisitor);
        System.out.println("----------Visitor end---------");

        System.out.println("\n----------Chain of Responsibility begin---------");
        Logger loggerChain = getChainOfLoggers();

        System.out.println("--- Запит рівня INFO ---");
        loggerChain.logMessage(Logger.INFO, "Це звичайна інформація.");

        System.out.println("\n--- Запит рівня DEBUG ---");
        loggerChain.logMessage(Logger.DEBUG, "Це повідомлення для відладки.");

        System.out.println("\n--- Запит рівня ERROR ---");
        loggerChain.logMessage(Logger.ERROR, "Це критична помилка!");
        System.out.println("----------Chain of Responsibility end---------");
    
        System.out.println("\n----------Command begin---------");
        // Створюємо отримувача
        Light livingRoomLight = new Light();

        // Створюємо команди
        Command switchOn = new TurnOnCommand(livingRoomLight);
        Command switchOff = new TurnOffCommand(livingRoomLight);

        // Створюємо ініціатора (пульт)
        RemoteControl remote = new RemoteControl();

        // Вмикаємо світло
        remote.setCommand(switchOn);
        remote.pressButton();

        // Вимикаємо світло
        remote.setCommand(switchOff);
        remote.pressButton();
        System.out.println("----------Command end---------");

        System.out.println("\n----------Iterator begin---------");
        NameRepository namesRepository = new NameRepository();

        System.out.println("--- Список імен (через ітератор) ---");
        
        for (Iterator iter = namesRepository.getIterator(); iter.hasNext(); ) {
            String name = (String) iter.next();
            System.out.println("Ім'я: " + name);
        }
        System.out.println("----------Iterator end---------");
    }
}
