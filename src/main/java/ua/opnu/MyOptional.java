package ua.opnu;

/**
 * Спрощений аналог java.util.Optional: контейнер, у якому або є значення типу T,
 * або значення немає.
 */
public class MyOptional<T> {

    private T value;
    private boolean present;

    // Порожній об'єкт - значення відсутнє
    public MyOptional() {
        this.value = null;
        this.present = false;
    }

    // Об'єкт зі значенням; null як значення не допускається
    public MyOptional(T value) {
        if (value == null) {
            throw new IllegalArgumentException("MyOptional не приймає null");
        }
        this.value = value;
        this.present = true;
    }

    public boolean isPresent() {
        return present;
    }

    public boolean isEmpty() {
        return !isPresent();
    }

    public T get() {
        if (!present) {
            throw new IllegalStateException("Значення відсутнє");
        }
        return value;
    }

    public T orElse(T defaultValue) {
        return present ? value : defaultValue;
    }

    @Override
    public String toString() {
        if (present) {
            return "MyOptional[value=" + value + "]";
        }
        return "MyOptional[empty]";
    }
}
