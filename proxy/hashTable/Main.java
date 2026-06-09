
import java.util.Hashtable;
import java.util.Map;

class DeepHashtable extends Hashtable<String, String> {

    @Override
    public synchronized DeepHashtable clone() {
        DeepHashtable copy = new DeepHashtable();
        for (Map.Entry<String, String> entry : this.entrySet()) {
            copy.put(new String(entry.getKey()),
                    new String(entry.getValue()));
        }
        return copy;
    }
}

class LargeHashtable {

    private DeepHashtable realTable;

    private boolean isCopied;

    public LargeHashtable() {
      this.realTable = new DeepHashtable();
      this.isCopied = true;
    }

    private LargeHashtable(DeepHashtable sharedTable) {
      this.realTable = sharedTable;
      this.isCopied = false;
    }

    public synchronized LargeHashtable clone() {
      this.isCopied = false;
      return new LargeHashtable(this.realTable);
    }

    private synchronized void ensurePrivateCopy() {
      if (!isCopied) {
        System.out.println("[Proxy] Modification detected — deep copying now.");
        this.realTable = this.realTable.clone();
        this.isCopied = true;
      }
    }

    public String get(String key) {
        return realTable.get(key);
    }

    public boolean containsKey(String key) {
        return realTable.containsKey(key);
    }

    public int size() {
        return realTable.size();
    }

    public void put(String key, String value) {
        ensurePrivateCopy();
        realTable.put(key, value);
    }

    public void remove(String key) {
        ensurePrivateCopy();
        realTable.remove(key);
    }

    @Override
    public String toString() {
        return realTable.toString();
    }
}

public class Main {

    public static void main(String[] args) {

        LargeHashtable original = new LargeHashtable();
        original.put("name", "Alice");
        original.put("city", "Thimphu");
        original.put("role", "Engineer");

        System.out.println("Original before clone: " + original);

        LargeHashtable cloned = original.clone();
        System.out.println("Cloned (shares same table): " + cloned);

        System.out.println("\n[Client A] Fetching...");
        System.out.println("name  = " + cloned.get("name"));
        System.out.println("city  = " + cloned.get("city"));

        System.out.println("\n[Client B] Modifying original...");
        original.put("role", "Manager");

        System.out.println("\nOriginal after modification: " + original);
        System.out.println("Cloned still sees old data:  " + cloned);
    }
}
