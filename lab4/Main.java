import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {
        // Тестові дані
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.5, 4.5);
        List<String> strings = Arrays.asList("Apple", "Banana", "Kiwi", "", "Orange", "Pear");
        String sentence = "Java is a powerful programming language";

        System.out.println("1. Непарні числа: " + filterOddNumbers(numbers)); // 1
        System.out.println("2. Середнє значення: " + findAverage(doubles)); // 2
        System.out.println("3. Сортування (алфавіт): " + sortAlphabetically(strings)); // 3.
        System.out.println("4. Сума парних чисел: " + sumOfEvens(numbers)); // 4
        System.out.println("5. Факторіал (5): " + calculateFactorial(5)); // 5
        System.out.println("6. Множення та сума: " + multiplyAndSum(numbers)); // 6
        System.out.println("7. Квадрати чисел: " + squareNumbers(numbers)); // 7
        System.out.println("8. Сортування за довжиною: " + sortByLength(strings)); // 8
        System.out.println("9. Кількість слів у реченні: " + countWords(sentence)); // 9
        System.out.println("10. Перший непорожній рядок: " + findFirstNonEmpty(strings)); // 10
        System.out.println("11. Всі починаються з великої: " + allStartWithUppercase(strings)); // 11
        System.out.println("12. Друге за величиною число: " + findSecondLargest(numbers)); // 12
        System.out.println("13. Найбільше парне число: " + findMaxEven(numbers)); // 13
    }

    // 1. Відфільтрувати непарні числа
    public static List<Integer> filterOddNumbers(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
    }

    // 2. Середнє значення
    public static double findAverage(List<Double> list) {
        return list.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    // 3. Сортування в алфавітному порядку
    public static List<String> sortAlphabetically(List<String> list) {
        return list.stream().sorted().collect(Collectors.toList());
    }

    // 4. Сума всіх парних чисел
    public static int sumOfEvens(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
    }

    // 5. Факторіал заданого числа
    public static long calculateFactorial(int n) {
        return LongStream.rangeClosed(1, n).reduce(1, (a, b) -> a * b);
    }

    // 6. Множення та підсумовування всіх елементів
    // (Реалізовано як вивід обох результатів через Custom Object або String для зручності)
    public static String multiplyAndSum(List<Integer> list) {
        int sum = list.stream().reduce(0, Integer::sum);
        long product = list.stream().reduce(1, (a, b) -> a * b);
        return "Сума: " + sum + ", Добуток: " + product;
    }

    // 7. Квадрат кожного числа
    public static List<Integer> squareNumbers(List<Integer> list) {
        return list.stream().map(n -> n * n).collect(Collectors.toList());
    }

    // 8. Сортування рядків за довжиною
    public static List<String> sortByLength(List<String> list) {
        return list.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList());
    }

    // 9. Кількість слів у реченні
    public static long countWords(String sentence) {
        return Stream.of(sentence.trim().split("\\s+")).count();
    }

    // 10. Перший непорожній рядок
    public static String findFirstNonEmpty(List<String> list) {
        return list.stream().filter(s -> !s.isEmpty()).findFirst().orElse("Не знайдено");
    }

    // 11. Чи всі рядки починаються з великої літери
    public static boolean allStartWithUppercase(List<String> list) {
        return list.stream()
                .filter(s -> !s.isEmpty())
                .allMatch(s -> Character.isUpperCase(s.charAt(0)));
    }

    // 12. Друге за величиною число
    public static Integer findSecondLargest(List<Integer> list) {
        return list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
    }

    // 13. Найбільше парне число
    public static Integer findMaxEven(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).max(Integer::compare).orElse(null);
    }
}