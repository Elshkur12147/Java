import java.util.ArrayList;
import java.util.List;

/**
 * Вспомогательные обобщённые методы (Задания 2 и 3).
 * Простой синтаксис, без Stream API.
 */
public class CollectionHelper {

    //2.1
    public static <T extends Point> void shiftLine(GenericLine<T> line) {
        T start = line.getStart();
        double x = start.getX();
        if (x >= 0) {
            start.setX(x + 10);
        } else {
            start.setX(x - 10);
        }
    }

    // 3.1
    public static <T, P> List<P> map(List<T> list, ApplyFunction<T, P> f) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(f.apply(item));
        }
        return result;
    }

    // 3.2
    public static <T> List<T> filter(List<T> list, TestFunction<T> test) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (test.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // 3.3
    
    public static <T> T reduce(List<T> list, ReduceFunction<T> f, T nullValue) {
        if (list == null || list.isEmpty()) {
            return nullValue;
        }
        T acc = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            acc = f.reduce(acc, list.get(i));
        }
        return acc;
    }

    // 3.4
    public static <T, P> P collect(List<T> list,
                                   SupplierFunction<P> supplier,
                                   BiConsumerFunction<P, T> consumer) {
        P collection = supplier.get();
        for (T item : list) {
            consumer.accept(collection, item);
        }
        return collection;
    }
}
