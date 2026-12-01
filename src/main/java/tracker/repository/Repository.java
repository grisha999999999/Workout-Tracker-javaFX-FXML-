package tracker.repository;

import java.util.ArrayList;
import java.util.List;

public class Repository<T> {
    private List<T> repository;

    public List<T> getAll() {
        return new ArrayList<>(repository);
    }
    public T getByIndex(int index) {
        return repository.get(index);
    }

    public void addItem(T item) {
        repository.add(item);
    }
    public void removeItem(T item) {
        repository.remove(item);
    }
}
