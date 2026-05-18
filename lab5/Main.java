import Decorator.*;
import Factory_Method.*;
import Strategy.*;
import java.util.function.Function;


public class Main {
    public static void main(String[] args) {
        System.out.println("============== Factory Method Start ==============");
        // 1. Створюємо PDF документ через функціональну фабрику
        Document pdf = DocumentFactory.createDocument(DocumentType.PDF);
        System.out.println("Створено: " + pdf);

        // 2. Створюємо TXT документ
        Document txt = DocumentFactory.createDocument(DocumentType.TXT);
        System.out.println("Створено: " + txt);
        
        // Перевірка типу через метод інтерфейсу
        System.out.println("Тип другого документа: " + txt.documentType());
        System.out.println("============== Factory Method End ==============");
        
        System.out.println("============== Decorator Start ==============");
        // ====================================================
        // Створюємо ланцюжок доповнень через композицію функцій
        Function<Pizza, Pizza> cheeseAndSalami = PizzaDecorators.withCheese()
        .andThen(PizzaDecorators.withSalami());

        // Застосовуємо цей ланцюжок до базової піци
        Pizza myPizza = cheeseAndSalami.apply(new BasicPizza());

        System.out.println("Замовлення: " + myPizza.getDescription());
        System.out.println("Ціна: " + myPizza.getCost() + " грн");
        System.out.println("============== Decorator End ==============");

        System.out.println("============== Strategy Start ==============");
        PlayerContext player = new PlayerContext();

        System.out.println("--- Демонстрація функціональної Стратегії ---");

        // 1. Стратегія атаки через лямбду
        player.setStrategy(() -> System.out.println("Персонаж атакує мечем! -15 HP"));
        player.action();

        // 2. Стратегія захисту через лямбду
        player.setStrategy(() -> System.out.println("Персонаж закрився щитом. Урон заблоковано."));
        player.action();

        // 3. Нова стратегія (наприклад, лікування), яку ми додали без створення нового файлу
        player.setStrategy(() -> System.out.println("Персонаж випив зілля і відновив +20 HP"));
        player.action();
        System.out.println("============== Strategy End ==============");
    }
}
