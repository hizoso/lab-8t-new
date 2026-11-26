package ua.opnu;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.function.Predicate;

public class Main {

    static void main() {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
    }

    // ---------------- Завдання 1. MyOptional ----------------
    static void task1() {
        System.out.println("=== Завдання 1. MyOptional<T> ===");

        // 1. Порожнє значення (наприклад, у користувача немає по-батькові)
        MyOptional<String> middleName = new MyOptional<>();
        System.out.println(middleName); // MyOptional[empty]
        System.out.println("isPresent: " + middleName.isPresent()); // false
        System.out.println("orElse: " + middleName.orElse("немає")); // "немає"

        // 2. Заповнене значення (наприклад, логін користувача)
        MyOptional<String> username = new MyOptional<>("admin");
        System.out.println(username); // MyOptional[value=admin]
        System.out.println("isPresent: " + username.isPresent()); // true
        System.out.println("get(): " + username.get()); // "admin"
        System.out.println("orElse: " + username.orElse("guest")); // "admin"

        // 3. Перевіримо, що get() на порожньому об'єкті кидає помилку
        try {
            String test = middleName.get(); // має кинути IllegalStateException
            System.out.println("unexpected: " + test);
        } catch (IllegalStateException ex) {
            System.out.println("Очікуваний виняток: " + ex.getMessage());
        }

        // 4. Перевіримо, що конструктор не приймає null
        try {
            MyOptional<String> broken = new MyOptional<>(null);
            System.out.println("unexpected: " + broken);
        } catch (IllegalArgumentException ex) {
            System.out.println("Правильно не дозволив null: " + ex.getMessage());
        }

        // 5. Той самий клас з іншим типом
        MyOptional<Integer> age = new MyOptional<>(19);
        System.out.println(age + ", isEmpty: " + age.isEmpty());
    }

    // ---------------- Завдання 2. Comparable<BookData> ----------------
    static void task2() {
        System.out.println("\n=== Завдання 2. BookData implements Comparable ===");

        BookData[] books = {
                new BookData("Чистий код", "Роберт Мартін", 120, 552.0),
                new BookData("Effective Java", "Джошуа Блох", 80, 384.0),
                new BookData("Кобзар", "Тарас Шевченко", 200, 960.0),
                new BookData("Head First Java", "Кеті Сієрра", 50, 210.0),
                new BookData("Алгоритми", "Томас Кормен", 40, 184.0)
        };

        Arrays.sort(books);
        for (BookData book : books) {
            System.out.println(book);
        }
    }

    // ---------------- Завдання 3. Узагальнений printArray() ----------------
    static void task3() {
        System.out.println("\n=== Завдання 3. Printer.printArray() ===");

        Printer myPrinter = new Printer();
        Integer[] intArray = {1, 2, 3};
        String[] stringArray = {"Hello", "World"};
        myPrinter.printArray(intArray);
        myPrinter.printArray(stringArray);
    }

    // ---------------- Завдання 4. Узагальнений filter() ----------------
    static void task4() {
        System.out.println("\n=== Завдання 4. Узагальнений filter() ===");

        // Масив усередині filter() створюється як Object[], тому результат
        // зберігаємо у змінну типу Object[] (приведення до Integer[] дало б
        // ClassCastException під час виконання)
        Integer[] numbers = {5, -3, 12, 0, 7, -8, 21, 4};
        Object[] positive = filter(numbers, n -> n > 0);
        System.out.println("Додатні числа: " + Arrays.toString(positive));

        String[] cities = {"Одеса", "Київ", "Львів", "Ізмаїл", "Дніпро", "Харків"};
        Object[] longNames = filter(cities, s -> s.length() > 5);
        System.out.println("Назви довші за 5 символів: " + Arrays.toString(longNames));
    }

    @SuppressWarnings("unchecked")
    static <T> T[] filter(T[] input, Predicate<T> p) {
        T[] result = (T[]) new Object[input.length];

        int counter = 0;
        for (T element : input) {
            if (p.test(element)) {
                result[counter] = element;
                counter++;
            }
        }

        return Arrays.copyOfRange(result, 0, counter);
    }

    // ---------------- Завдання 5. Узагальнений contains() ----------------
    static void task5() {
        System.out.println("\n=== Завдання 5. Узагальнений contains() ===");

        String[] words = {"java", "generics", "lambda", "stream"};
        System.out.println("contains(words, \"lambda\") = " + contains(words, "lambda"));
        System.out.println("contains(words, \"python\") = " + contains(words, "python"));

        Integer[] marks = {60, 74, 90, 100};
        System.out.println("contains(marks, 90) = " + contains(marks, 90));
        System.out.println("contains(marks, 59) = " + contains(marks, 59));
    }

    // T повинен реалізовувати Comparable<T>, V - бути типом T або його підкласом
    static <T extends Comparable<T>, V extends T> boolean contains(T[] array, V element) {
        for (T item : array) {
            if (item.compareTo(element) == 0) {
                return true;
            }
        }
        return false;
    }

    // ---------------- Завдання 6. Кортежі ----------------
    static void task6() {
        System.out.println("\n=== Завдання 6. GenericTwoTuple / GenericThreeTuple ===");

        // Метод повертає одразу два значення: мінімум і максимум масиву
        GenericTwoTuple<Integer, Integer> minMax = minMax(new int[]{17, 4, 89, -2, 33});
        System.out.println("Мінімум і максимум: " + minMax);
        System.out.println("min = " + minMax.first + ", max = " + minMax.second);

        GenericTwoTuple<String, Double> student = new GenericTwoTuple<>("Волков Георгій", 86.0);
        System.out.println("Студент: " + student.first + ", рейтинг: " + student.second);

        // Кортеж з трьох елементів різних типів
        GenericThreeTuple<String, Integer, LocalDate> exam =
                new GenericThreeTuple<>("ООП", 92, LocalDate.of(2026, 6, 12));
        System.out.println("Іспит: " + exam);
        System.out.println("Предмет: " + exam.getFirst() + ", бали: " + exam.getSecond()
                + ", дата: " + exam.getThree());

        GenericThreeTuple<String, String, Boolean> login =
                new GenericThreeTuple<>("admin", "Адміністратор", true);
        System.out.println("Користувач: " + login);
    }

    static GenericTwoTuple<Integer, Integer> minMax(int[] array) {
        int min = array[0];
        int max = array[0];
        for (int value : array) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        return new GenericTwoTuple<>(min, max);
    }
}
