import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Concrete handler
public class Reporter extends Handler {
  private Map<String, List<String>> reportByState = new TreeMap<>();

  public void handle(CallRecord record) {
    if (record.isASalesLead()) {
      String state = record.getCustomer().getAddress().getState();

      reportByState.computeIfAbsent(state, k -> new ArrayList<>()).add(record.getCustomer().getFullName());
      System.out.println("[Reporter] Recorded: " + record.getCustomer().getFullName() + " (State: " + state + ")");
    }
  }

  public void generateReport() {
    System.out.println("\n========= SALES LEADS REPORT BY STATE =========");
    if (reportByState.isEmpty()) {
      System.out.println("  No sales leads found.");
      return;
    }
    reportByState.forEach((state, names) -> {
      System.out.println("  State: " + state + " (" + names.size() + " lead(s))");
      names.forEach(name -> System.out.println("    - " + name));
    });
    System.out.println("================================================");
  }
}
