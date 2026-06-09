import java.io.FileWriter;

// Concrete handler
public class Validator extends Handler {
  @Override
  public void handle(CallRecord record) {
    Customer c = record.getCustomer();
    boolean valid = c.getAddress().isComplete() && isNonEmpty(c.getEmail()) && isNonEmpty(c.getFullName())
        && isNonEmpty(c.getPhone());

    if (valid) {
      record.setValid(true);
      System.out.println("[validator] VALID: " + record.getCustomer().getFullName());
      handleNext(record);
    } else {
      try (FileWriter writer = new FileWriter("discarded-requests.txt", true)) {
        writer.write(record.toString());
      } catch (Exception e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
      }
      System.out.println("[validator] INVALID: " + record.getCustomer().getFullName());
    }
  }

  private boolean isNonEmpty(String s) {
    return s != null && !s.trim().isEmpty();
  }
}
