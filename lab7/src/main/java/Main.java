import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.observables.ConnectableObservable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class Main {

    // Кошик для підписок, щоб IDE не видавала попереджень про "невикористані результати"
    private static final CompositeDisposable bag = new CompositeDisposable();

    // --- 1.1. Рефакторинг (Java Streams) ---
    enum Status { DELIVERED, PENDING, CANCELLED }
    record Order(String id, Status status, double amount) {}

    public static void task1_1() {
        List<Order> orders = Arrays.asList(
            new Order("0-001", Status.DELIVERED, 1500.00),
            new Order("0-002", Status.PENDING, 300.00),
            new Order("0-003", Status.CANCELLED, 75.00),
            new Order("0-004", Status.DELIVERED, 2200.00),
            new Order("0-005", Status.PENDING, 450.00),
            new Order("0-006", Status.DELIVERED, 980.00)
        );
        long count = orders.stream().filter(o -> o.status() == Status.DELIVERED).count();
        double totalAmount = orders.stream().filter(o -> o.status() == Status.DELIVERED).mapToDouble(Order::amount).sum();
        System.out.println("Виконаних замовлень: " + count + "\nЗагальна сума: " + totalAmount);
    }

    // --- 1.2. Порівняння підходів ---
    public static void task1_2() {
        List<String> cities = Arrays.asList("Київ", "Харків", "Одеса", "Дніпро", "Запоріжжя", "Кривий Ріг", "Миколаїв", "Херсон", "Кропивницький", "Черкаси", "Суми", "Хмельницький", "Чернівці", "Каховка");
        bag.add(Observable.fromIterable(cities)
                .filter(city -> city.startsWith("К"))
                .map(String::toUpperCase)
                .toSortedList()
                .subscribe(list -> list.forEach(System.out::println)));
    }

    // --- 2.1. Перший Observable (Банкомат) ---
    public static void task2_1() {
        Observable<String> atmStream = Observable.just("Вставте картку", "Введіть PIN-код", "Оберіть суму: 500 грн", "Видача готівки...", "Дякуємо! Заберіть картку");
        System.out.println("[БАНКОМАТ] Сесію розпочато");
        bag.add(atmStream.subscribe(
            item -> System.out.println(">> " + item),
            err -> System.out.println("[БАНКОМАТ] Помилка: " + err.getMessage()),
            () -> System.out.println("[БАНКОМАТ] Сесію завершено")
        ));
    }

    // --- 2.2. Холодний vs Гарячий Observable ---
    public static void task2_2() throws InterruptedException {
        Observable<String> matches = Observable.interval(500, TimeUnit.MILLISECONDS)
                .map(i -> "Матч #" + (i + 1) + " зіграно")
                .take(5);

        ConnectableObservable<String> hotMatches = matches.publish();
        hotMatches.connect();

        System.out.println("Підписник 1 підключається одразу:");
        bag.add(hotMatches.subscribe(res -> System.out.println("Sub 1: " + res)));

        Thread.sleep(1200); // Чекаємо, поки пройдуть перші матчі
        System.out.println("Підписник 2 підключається із запізненням:");
        bag.add(hotMatches.subscribe(res -> System.out.println("Sub 2: " + res)));
        Thread.sleep(2000);
    }

    // --- 3.1. map() та filter() ---
    record Product(String name, double priceUsd) {}
    public static void task3_1() {
        List<Product> products = Arrays.asList(
            new Product("Навушники Solo", 49.99), new Product("Клавіатура Logitech", 129.00),
            new Product("Монітор LG 27\"", 399.00), new Product("SSD Samsung 1TB", 110.00)
        );
        double rate = 41.5;
        bag.add(Observable.fromIterable(products)
                .filter(p -> p.priceUsd() > 100)
                .map(p -> p.name() + " - " + String.format("%.2f", p.priceUsd() * rate) + " грн (є в наявності)")
                .subscribe(System.out::println));
    }

    // --- 3.2. flatMap() та concatMap() ---
    record FoodOrder(String orderId, List<String> items) {}
    public static void task3_2() throws InterruptedException {
        List<FoodOrder> orders = Arrays.asList(
            new FoodOrder("ZAM-01", Arrays.asList("Піца Маргарита", "Кола 0.5л")),
            new FoodOrder("ZAM-02", Arrays.asList("Борщ", "Вареники", "Компот"))
        );
        System.out.println(">> Розгортання (flatMap):");
        bag.add(Observable.fromIterable(orders)
                .flatMap(order -> Observable.fromIterable(order.items()))
                .subscribe(item -> System.out.println(">> " + item)));
    }

    // --- 4.1. Single ---
    public static void task4_1() {
        bag.add(Single.just("Користувач #42: Іван Франко")
              .subscribe(res -> System.out.println("(+) Знайдено: " + res), err -> System.out.println("(-) Помилка")));
    }

    // --- 4.2. Maybe та Completable ---
    public static void task4_2() {
        Maybe<String> cacheMiss = Maybe.empty();
        bag.add(cacheMiss.defaultIfEmpty("Завантажено з БД")
                .subscribe(res -> System.out.println("[КЕШ (-)] Кеш-міс. Значення: " + res)));

        Completable validate = Completable.fromAction(() -> System.out.println("[ПОШУК] Перевірка даних...\n(+) Дані валідні"));
        Completable save = Completable.fromAction(() -> System.out.println("[DB] Збереження в БД...\n(+) Збережено"));
        Single<String> token = Single.just("eyJhbGciOiJIUzI1Ni...demo");

        bag.add(validate.andThen(save).andThen(token)
                .subscribe(res -> System.out.println("[ТОКЕН] Токен: " + res + "\n(+) Реєстрацію завершено успішно!"), Throwable::printStackTrace));
    }

    // --- 5.1. Schedulers ---
    public static void task5_1() throws InterruptedException {
        bag.add(Observable.just("photo_1.jpg")
                .subscribeOn(Schedulers.io())
                .doOnNext(img -> System.out.println("[io-1] [ЗАВАНТ] Завантаження: " + img))
                .observeOn(Schedulers.computation())
                .doOnNext(img -> System.out.println("[computation-1] [СТИСК] Стиснення: " + img))
                .observeOn(Schedulers.trampoline())
                .subscribe(img -> System.out.println("[main] [ФОТО] Відображення: " + img)));
        Thread.sleep(500);
    }

    // --- 5.2. Паралельна обробка через flatMap + Schedulers ---
    record ServiceCall(String serviceName, int delayMs) {}
    public static void task5_2() throws InterruptedException {
        List<ServiceCall> services = Arrays.asList(
            new ServiceCall("UserService", 800), new ServiceCall("OrderService", 1200), new ServiceCall("RecommendationService", 600)
        );
        long start = System.currentTimeMillis();
        bag.add(Observable.fromIterable(services)
                .flatMap(srv -> Observable.just(srv)
                        .delay(srv.delayMs(), TimeUnit.MILLISECONDS)
                        .subscribeOn(Schedulers.io())
                        .map(s -> "(+) " + s.serviceName() + " відповів за " + s.delayMs() + " мс"))
                .doOnComplete(() -> System.out.println("Загальний час (паралельно): ~" + (System.currentTimeMillis() - start) + " мс"))
                .subscribe(System.out::println));
        Thread.sleep(1500);
    }

    // --- 6.1. debounce() ---
    public static void task6_1() throws InterruptedException {
        List<String> words = Arrays.asList("К", "Ки", "Киї", "Київ", "Київ Ки");
        bag.add(Observable.fromIterable(words)
            .concatMap(word -> Observable.just(word).delay(word.equals("Київ") ? 400 : 100, TimeUnit.MILLISECONDS))
            .debounce(300, TimeUnit.MILLISECONDS)
            .subscribe(res -> System.out.println("[ПОШУК] Запит до API: \"" + res + "\"")));
        Thread.sleep(1500);
    }

    // --- 6.2. Flowable та Backpressure ---
    public static void task6_2() throws InterruptedException {
        bag.add(Observable.just("LOGIN:user1", "CLICK:btn_buy", "VIEW:product_42", "LOGIN:user2", "LOGOUT:user1", "CLICK:btn_cart")
                .buffer(5)
                .subscribe(batch -> System.out.println("[DB] Batch INSERT: " + batch)));

        AtomicInteger processed = new AtomicInteger();
        bag.add(Flowable.range(1, 1000)
                .onBackpressureDrop()
                .observeOn(Schedulers.io())
                .subscribe(i -> { Thread.sleep(10); processed.incrementAndGet(); }));
        Thread.sleep(1000);
        System.out.println("[ЗВІТ] Оброблено: ~" + processed.get() + "\n[ЗВІТ] Відкинуто: ~" + (1000 - processed.get()));
    }

    // --- 7.1. Обробка помилок ---
    public static void task7_1() {
        bag.add(Observable.error(new RuntimeException("Сервіс впав"))
               .onErrorReturn(err -> "Використовується кешований курс: USD -> UAH: 41.00")
               .subscribe(System.out::println));
    }

    // --- 7.2. retry() з експоненційним backoff ---
    public static void task7_2() throws InterruptedException {
        AtomicInteger attemptCount = new AtomicInteger(0);
        Observable<String> unstableApiCall = Observable.create(emitter -> {
            int attempt = attemptCount.incrementAndGet();
            System.out.println("[ПОВТОР] Спроба #" + attempt);
            if (attempt < 4) emitter.onError(new IOException("Timeout"));
            else { emitter.onNext("(+) Відповідь API: {status: 'ok'}"); emitter.onComplete(); }
        });

        bag.add(unstableApiCall
            .retryWhen(errors -> errors.zipWith(Observable.range(1, 4), (err, i) -> i)
                .flatMap(retryCount -> {
                    long delay = (long) Math.pow(2, retryCount - 1);
                    System.out.println("Очікуємо " + delay + " сек перед повтором...");
                    return Observable.timer(delay, TimeUnit.SECONDS);
                }))
            .subscribe(System.out::println, err -> {}));
        Thread.sleep(8000);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== ЗАВДАННЯ 1.1 ==="); task1_1();
        System.out.println("\n=== ЗАВДАННЯ 1.2 ==="); task1_2();
        System.out.println("\n=== ЗАВДАННЯ 2.1 ==="); task2_1();
        System.out.println("\n=== ЗАВДАННЯ 2.2 ==="); task2_2();
        System.out.println("\n=== ЗАВДАННЯ 3.1 ==="); task3_1();
        System.out.println("\n=== ЗАВДАННЯ 3.2 ==="); task3_2();
        System.out.println("\n=== ЗАВДАННЯ 4.1 ==="); task4_1();
        System.out.println("\n=== ЗАВДАННЯ 4.2 ==="); task4_2();
        System.out.println("\n=== ЗАВДАННЯ 5.1 ==="); task5_1();
        System.out.println("\n=== ЗАВДАННЯ 5.2 ==="); task5_2();
        System.out.println("\n=== ЗАВДАННЯ 6.1 ==="); task6_1();
        System.out.println("\n=== ЗАВДАННЯ 6.2 ==="); task6_2();
        System.out.println("\n=== ЗАВДАННЯ 7.1 ==="); task7_1();
        System.out.println("\n=== ЗАВДАННЯ 7.2 ==="); task7_2();
    }
}