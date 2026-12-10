package Practical_20;

public class Box<T> {

    private T value;

    public void store(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}