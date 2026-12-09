// Section 4: Two type parameters
public class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public Pair<V, K> swap() {
        Pair<V, K> swapped = new Pair<>(value, key);
        return swapped;
    }

    @Override
    public String toString() {
        String description = "(" + key + ", " + value + ")";
        return description;
    }
}
