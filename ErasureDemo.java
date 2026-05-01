package lab4;

import java.util.ArrayList;
import java.util.List;
// Імпорт класів ArrayList і List для роботи зі списками.

public final class ErasureDemo {
// Оголошення публічного фінального класу. final означає, що його не можна успадковувати.

    private ErasureDemo() {}
    // Приватний конструктор, щоб заборонити створення об’єктів цього класу.
    // Клас використовується як утиліта зі статичними методами.

    public static void run() {
        // Основний метод, який демонструє механізм type erasure.

        List<String> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        // Створюються два списки: один для рядків, інший для цілих чисел.

        a.add("hello");
        b.add(123);
        // Додаються елементи у відповідні списки.

        System.out.println("Type erasure demo:");
        System.out.println(" a.getClass() = " + a.getClass().getName());
        System.out.println(" b.getClass() = " + b.getClass().getName());
        System.out.println(" a.getClass() == b.getClass()? " + (a.getClass() == b.getClass()));
        // Виводить інформацію про класи об’єктів.
        // Через механізм type erasure у Java обидва списки мають однаковий клас — java.util.ArrayList.
        // Тобто інформація про параметри типів (String, Integer) стирається під час компіляції.

        // if (a instanceof List<String>) { } // compile-time error
        // new T() // impossible
        // Коментарі показують обмеження generics:
        // - Неможливо перевірити instanceof з конкретним параметром типу.
        // - Неможливо створити новий об’єкт типу T напряму.
    }
}
