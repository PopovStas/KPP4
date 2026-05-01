package lab4;

import java.util.List;
// Імпорт класу List для роботи зі списками.

public final class Utils {
// Оголошення публічного фінального класу Utils.
// final означає, що його не можна успадковувати.
// Клас використовується як утиліта зі статичними методами.

    private Utils() {}
    // Приватний конструктор, щоб заборонити створення об’єктів цього класу.
    // Це утилітний клас, тому він не має екземплярів.

    // Generic method #1: print any array
    public static <T> void printArray(T[] array, String title) {
        // Узагальнений метод printArray.
        // <T> означає, що метод працює з масивами будь-якого типу.

        System.out.println(title);
        // Виводить заголовок.

        for (T element : array) {
            System.out.println(" " + element);
        }
        // Перебирає всі елементи масиву і виводить їх.
    }

    // Generic method #2: find max in List<T> using Comparable
    public static <T extends Comparable<? super T>> T max(List<T> list) {
        // Узагальнений метод max.
        // <T extends Comparable<? super T>> означає, що тип T має реалізовувати інтерфейс Comparable.
        // Це дозволяє порівнювати елементи списку.

        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List is empty");
        }
        // Перевірка: якщо список порожній або null, кидає виняток.

        T best = list.get(0);
        // Початково найкращий елемент — перший у списку.

        for (T x : list) {
            if (x.compareTo(best) > 0) {
                best = x;
            }
        }
        // Перебирає всі елементи списку.
        // Якщо поточний елемент більший за best (за правилом compareTo), оновлює best.

        return best;
        // Повертає найбільший елемент списку.
    }
}
