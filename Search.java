import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Search<V> {
    protected Vertex<V> source;

    protected Map<Vertex<V>, Vertex<V>> parentMap;

    public Search(Vertex<V> source) {
        this.source = source;
        this.parentMap = new HashMap<>();
    }

    public boolean hasPathTo(Vertex<V> destination) {
        return parentMap.containsKey(destination) || destination.equals(source);
    }

    public List<Vertex<V>> pathTo(Vertex<V> destination) {
        if (!hasPathTo(destination)) {
            return null;
        }

        List<Vertex<V>> path = new ArrayList<>();

        for (Vertex<V> v = destination; v != null; v = parentMap.get(v)) {
            path.add(v);
        }

        Collections.reverse(path);
        return path;
    }
}