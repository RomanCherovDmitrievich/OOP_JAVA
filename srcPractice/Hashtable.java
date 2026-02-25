import java.util.*;
import java.util.Map.Entry;

public class Hashtable<K, V> implements Map<K, V> {
    private final Map<K, V> internalMap = new HashMap<>(); // или Hashtable?
    private boolean hasNullKey = false;
    private V nullValue;

    public Hashtable() {
    }

    // синхронизация для потокобезопасности
    private synchronized void checkValueNotNull(V value) {
        if (value == null) {
            throw new NullPointerException();
        }
    }

    @Override
    public synchronized V put(K key, V value) {
        checkValueNotNull(value);
        if (key == null) {
            V old = nullValue;
            nullValue = value;
            hasNullKey = true;
            return old;
        } else {
            return internalMap.put(key, value);
        }
    }

    @Override
    public synchronized V get(Object key) {
        if (key == null) {
            return hasNullKey ? nullValue : null;
        } else {
            return internalMap.get(key);
        }
    }

    @Override
    public synchronized V remove(Object key) {
        if (key == null) {
            if (hasNullKey) {
                V old = nullValue;
                nullValue = null;
                hasNullKey = false;
                return old;
            } else {
                return null;
            }
        } else {
            return internalMap.remove(key);
        }
    }

    @Override
    public synchronized boolean containsKey(Object key) {
        if (key == null) {
            return hasNullKey;
        } else {
            return internalMap.containsKey(key);
        }
    }

    @Override
    public synchronized boolean containsValue(Object value) {
        // value может быть null? по логике Hashtable бросает NPE, но здесь мы можем разрешить проверку наличия null значения.
        // Следуя духу Hashtable, лучше бросить NPE, если value == null, но для метода containsValue можно разрешить проверять наличие null, если такое значение было сохранено, но у нас null значения не сохраняются из-за проверки в put. Поэтому если value == null, всегда false.
        if (value == null) {
            return false;
        }
        if (hasNullKey && nullValue.equals(value)) {
            return true;
        }
        return internalMap.containsValue(value);
    }

    @Override
    public synchronized int size() {
        return internalMap.size() + (hasNullKey ? 1 : 0);
    }

    @Override
    public synchronized boolean isEmpty() {
        return internalMap.isEmpty() && !hasNullKey;
    }

    @Override
    public synchronized void clear() {
        internalMap.clear();
        hasNullKey = false;
        nullValue = null;
    }

    @Override
    public synchronized Set<K> keySet() {
        // Возвращаем множество, которое включает null, если он есть.
        Set<K> keys = new HashSet<>(internalMap.keySet());
        if (hasNullKey) {
            keys.add(null);
        }
        return Collections.synchronizedSet(keys); // для потокобезопасности
    }

    @Override
    public synchronized Collection<V> values() {
        Collection<V> values = new ArrayList<>(internalMap.values());
        if (hasNullKey) {
            values.add(nullValue);
        }
        return Collections.synchronizedCollection(values);
    }

    @Override
    public synchronized Set<Entry<K, V>> entrySet() {
        Set<Entry<K, V>> entries = new HashSet<>(internalMap.entrySet());
        if (hasNullKey) {
            // Создаем запись для null ключа
            entries.add(new AbstractMap.SimpleImmutableEntry<>(null, nullValue));
        }
        return Collections.synchronizedSet(entries);
    }

    // Остальные методы Map: putAll и т.д. тоже нужно синхронизировать
    @Override
    public synchronized void putAll(Map<? extends K, ? extends V> m) {
        for (Entry<? extends K, ? extends V> e : m.entrySet()) {
            put(e.getKey(), e.getValue());
        }
    }
}