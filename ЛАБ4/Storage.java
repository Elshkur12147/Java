//Хранилище
 
public class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    //Возвращает хранимое значение.
    public T get(T alternative) {
        if (value == null) {
            return alternative;
        }
        return value;
    }

    public boolean isNull() {
        return value == null;
    }

    @Override
    public String toString() {
        return "Хранилище[" + value + "]";
    }
}
