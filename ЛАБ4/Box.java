//Обобщённая коробка

public class Box<T> {
    private T item;

    public void put(T item) {
        if (this.item != null) {
            throw new RuntimeException("Коробка уже занята");
        }
        this.item = item;
    }

    public T take() {
        T tmp = item;
        item = null;
        return tmp;
    }

    public boolean isFull() {
        return item != null;
    }

    public T get() {
        return item;
    }

    @Override
    public String toString() {
        return "Коробка[" + item + "]";
    }
}
