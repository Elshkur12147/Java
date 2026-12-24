import java.util.Arrays;

//2.1
public class ImmutableIntList {
    private int[] data;

    //Из перечня чисел или массива 
    public ImmutableIntList(int... values) {
        data = Arrays.copyOf(values, values.length);
    }

    //Копия другого списка
    public ImmutableIntList(ImmutableIntList other) {
        data = Arrays.copyOf(other.data, other.data.length);
    }

    public int get(int index) {
        if (index < 0 || index >= data.length) {
            throw new RuntimeException("Индекс вне диапазона: " + index);
        }
        return data[index];
    }

    public void set(int index, int value) {
        if (index < 0 || index >= data.length) {
            throw new RuntimeException("Индекс вне диапазона: " + index);
        }
        data[index] = value;
    }

    public boolean isEmpty() {
        return data.length == 0;
    }

    public int size() {
        return data.length;
    }

    public int[] toArray() {
        return Arrays.copyOf(data, data.length);
    }

    @Override
    public String toString() {
        if (data.length == 0) return "[]";
        String s = "[" + data[0];
        for (int i = 1; i < data.length; i++) {
            s = s + ", " + data[i];
        }
        return s + "]";
    }
}
