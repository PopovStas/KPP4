package lab4;

import java.util.List;
// Імпорт класу List для роботи зі списками.

public final class WildcardDemo {
// Оголошення публічного фінального класу. final означає, що його не можна успадковувати.

    private WildcardDemo() {}
    // Приватний конструктор, щоб заборонити створення об’єктів цього класу.
    // Клас використовується як утиліта зі статичними методами.

    // 1) Unbounded wildcard
    public static void printUnknownList(List<?> list) {
        // Метод приймає список будь-якого типу (List<?>).
        // ? — невідомий тип (unbounded wildcard).

        System.out.println("Unbounded wildcard List<?>:");
        for (Object x : list) {
            System.out.println(" " + x);
        }
        // Перебирає елементи списку як Object і виводить їх.
    }

    // 2) Upper-bounded wildcard
    public static void printNumbers(List<? extends Number> list) {
        // Метод приймає список будь-яких числових типів (Integer, Double, Float тощо).
        // ? extends Number — верхня межа (upper-bounded wildcard).

        System.out.println("Upper-bounded wildcard List<? extends Number>:");
        for (Number n : list) {
            System.out.println(" " + n + " (doubleValue=" + n.doubleValue() + ")");
        }
        // Перебирає числа як Number і виводить їх разом із значенням doubleValue().
    }

    // 3) Lower-bounded wildcard
    public static void addSomeIntegers(List<? super Integer> list) {
        // Метод приймає список, який може містити Integer або будь-який його супертип (наприклад, Object).
        // ? super Integer — нижня межа (lower-bounded wildcard).

        System.out.println("Lower-bounded wildcard List<? super Integer>:");
        list.add(10);
        list.add(20);
        list.add(30);
        // Додає кілька цілих чисел у список.

        for (Object x : list) {
            System.out.println(" " + x);
        }
        // Перебирає елементи як Object і виводить їх.
    }
}
