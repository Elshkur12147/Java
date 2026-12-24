// Принимает коллекцию и элемент, добавляет элемент. 
public interface BiConsumerFunction<P, T> {
    void accept(P collection, T item);
}
