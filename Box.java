package lab4;

public class Box<T> {
// Оголошення узагальненого (generic) класу Box.
// <T> означає, що клас працює з будь-яким типом даних (наприклад, String, Integer, Double).

    private T value;
    // Поле value типу T. Зберігає значення будь-якого типу, який буде переданий при створенні об’єкта.

    public Box() {}
    // Конструктор без параметрів. Створює порожній контейнер Box.

    public Box(T value) {
        this.value = value;
    }
    // Конструктор з параметром. Дозволяє одразу задати значення при створенні об’єкта.

    public void set(T value) {
        this.value = value;
    }
    // Метод set — встановлює нове значення у Box.

    public T get() {
        return value;
    }
    // Метод get — повертає значення, яке зберігається у Box.

    @Override
    public String toString() {
        return "Box{value=" + value + "}";
    }
    // Перевизначення методу toString().
    // Повертає текстове представлення об’єкта у форматі: Box{value=...}.
}
