import java.util.Iterator;

/**
 * All concrete Menu classes need to implement the Menu interface, which means each concrete Menu is responsible for creating
 * the appropriate concrete Iterator class.
 */
public interface Menu{ // Aggregate interface
    public Iterator<MenuItem> createIterator();
}
