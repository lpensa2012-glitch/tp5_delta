package unlar.edu.ar.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class GenericInMemoryRepository<T>
        implements IgenericRepository<T, Long> {

    protected final ConcurrentHashMap<Long, T> dataStore;
    protected final AtomicLong idGenerator;

    public GenericInMemoryRepository() {
        this.dataStore = new ConcurrentHashMap<>();
        this.idGenerator = new AtomicLong(1);
    }

    public List<T> findAll() {
        return new ArrayList<>(dataStore.values());
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(dataStore.get(id));
    }

    public void deleteById(Long id) {
        dataStore.remove(id);
    }

    public boolean existsById(Long id) {
        return dataStore.containsKey(id);
    }

    public long count() {
        return dataStore.size();
    }
}