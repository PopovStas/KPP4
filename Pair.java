package lab4;

public class Pair<K, V> {
// Оголошення узагальненого (generic) класу Pair.
// Він має два параметри типів: K (ключ) і V (значення).

    private final K key;
    // Поле key — зберігає ключ. final означає, що його не можна змінити після створення об’єкта.

    private final V value;
    // Поле value — зберігає значення. Також final, щоб забезпечити незмінність.

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    // Конструктор класу. Приймає ключ і значення, зберігає їх у відповідних полях.

    public K getKey() { return key; }
    // Метод для отримання ключа.

    public V getValue() { return value; }
    // Метод для отримання значення.

    @Override
    public String toString() {
        return "Pair{key=" + key + ", value=" + value + "}";
    }
    // Перевизначення методу toString().
    // Повертає текстове представлення об’єкта у форматі: Pair{key=..., value=...}.
}
