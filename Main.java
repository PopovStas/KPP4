package lab4;

import java.util.Arrays;
import java.util.*;
// Імпорт усіх класів з пакету java.util (Scanner, List, ArrayList, Arrays тощо).

public class Main {
// Оголошення публічного класу Main — точка входу програми.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Створюється Scanner для зчитування введення користувача.

        System.out.println("LR4: Generics (Variant 17)\n");
        // Виводить заголовок лабораторної роботи.

        demoGenericClass_Box(sc);
        demoGenericClass_Pair(sc);
        demoGenericMethod_PrintArray(sc);
        demoGenericMethod_Max(sc);
        demoBoundedTypes(sc);
        demoWildcards(sc);
        demoTypeErasure();
        // Викликає послідовно всі демонстраційні методи.

        System.out.println("\nProgram finished");
        // Завершальне повідомлення.
    }

    // 1) Generic class: Box<T>
    private static void demoGenericClass_Box(Scanner sc) {
        System.out.println("1) Generic class: Box<T>");
        System.out.print("Введіть рядок для Box<String>: ");
        String input = sc.nextLine();

        Box<String> box = new Box<>(input);
        // Створює об’єкт узагальненого класу Box з типом String.

        System.out.println(" " + box);
        System.out.println(" box.get() = " + box.get());
        System.out.println();
    }

    // 2) Generic class with 2 type params: Pair<K,V>
    private static void demoGenericClass_Pair(Scanner sc) {
        System.out.println("2) Generic class: Pair<K,V>");
        System.out.print("Введіть ключ (String): ");
        String key = sc.nextLine();
        System.out.print("Введіть значення (Double): ");
        Double value = sc.nextDouble();
        sc.nextLine(); // очистка буфера

        Pair<String, Double> pair = new Pair<>(key, value);
        // Створює об’єкт узагальненого класу Pair з типами String і Double.

        System.out.println(" " + pair);
        System.out.println(" pair.getKey() = " + pair.getKey());
        System.out.println(" pair.getValue() = " + pair.getValue());
        System.out.println();
    }

    // 3) Generic method: printArray(T[])
    private static void demoGenericMethod_PrintArray(Scanner sc) {
        System.out.println("3) Generic method: printArray(T[])");
        System.out.print("Скільки елементів у масиві String? ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] array = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print(" Введіть елемент " + (i+1) + ": ");
            array[i] = sc.nextLine();
        }

        class Utils {
            public static void printArray(int[] array, String title) {
                System.out.println(title + " " + Arrays.toString(array));
            }
        }
        // Викликає узагальнений метод printArray для масиву рядків.
        System.out.println();
    }

    // 4) Generic method with bound: max(List<T>)
    private static void demoGenericMethod_Max(Scanner sc) {
        System.out.println("4) Generic method with bound: max(List<T>)");
        System.out.print("Скільки слів у списку? ");
        int n = sc.nextInt();
        sc.nextLine();

        List<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print(" Введіть слово " + (i+1) + ": ");
            words.add(sc.nextLine());
        }

        String maxWord = Utils.max(words);
        // Викликає узагальнений метод max для списку рядків.

        System.out.println(" List = " + words);
        System.out.println(" max = " + maxWord + " (lexicographic)");
        System.out.println();
    }

    // 5) Bounded types: NumericStats<T extends Number>
    private static void demoBoundedTypes(Scanner sc) {
        System.out.println("5) Bounded types: NumericStats<T extends Number>");
        System.out.print("Скільки чисел у списку Integer? ");
        int n = sc.nextInt();

        List<Integer> nums = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print(" Введіть число " + (i+1) + ": ");
            nums.add(sc.nextInt());
        }
        sc.nextLine();

        NumericStats<Integer> stats = new NumericStats<>(nums);
        // Створює об’єкт узагальненого класу NumericStats для списку цілих чисел.

        System.out.println(" Numbers = " + nums);
        System.out.println(" Sum = " + stats.sum());
        System.out.println(" Average = " + stats.average());
        System.out.println(" First = " + stats.first());
        System.out.println();
    }

    // 6) Wildcards demo
    private static void demoWildcards(Scanner sc) {
        System.out.println("6) Wildcards demo");

        List<String> strings = Arrays.asList("A", "B", "C");
        List<Double> doubles = Arrays.asList(1.1, 2.2, 3.3);
        List<Object> objects = new ArrayList<>();

        WildcardDemo.printUnknownList(strings);
        WildcardDemo.printNumbers(doubles);
        WildcardDemo.addSomeIntegers(objects);
        // Демонструє використання wildcards (? extends, ? super) у методах.

        System.out.println();
    }

    // 7) Type erasure demo
    private static void demoTypeErasure() {
        System.out.println("7) Type erasure demo");
        ErasureDemo.run();
        // Демонструє механізм "type erasure" — видалення інформації про типи під час компіляції.
        System.out.println();
    }
}
