package lab4;


import java.util.List;
// Імпорт класу List для роботи зі списками чисел.

public class NumericStats<T extends Number> {
// Узагальнений (generic) клас NumericStats.
// <T extends Number> означає, що параметр типу T має бути підкласом Number (Integer, Double, Float тощо).
// Це дозволяє працювати з будь-якими числовими типами.

    private final List<T> numbers;
    // Поле numbers — список чисел типу T.
    // final означає, що посилання на список не можна змінити після створення об’єкта.

    public NumericStats(List<T> numbers) {
        this.numbers = numbers;
    }
    // Конструктор класу. Приймає список чисел і зберігає його у полі numbers.

    public double sum() {
        double s = 0.0;
        for (T x : numbers) {
            s += x.doubleValue();
        }
        return s;
    }
    // Метод sum — обчислює суму всіх чисел у списку.
    // Використовується метод doubleValue(), щоб перетворити будь-який числовий тип у double для обчислень.

    public double average() {
        if (numbers.isEmpty()) return 0.0;
        return sum() / numbers.size();
    }
    // Метод average — обчислює середнє значення.
    // Якщо список порожній, повертає 0.0, інакше — суму поділену на кількість елементів.

    public T first() {
        if (numbers.isEmpty()) return null;
        return numbers.get(0);
    }
    // Метод first — повертає перший елемент списку.
    // Якщо список порожній, повертає null.
}
