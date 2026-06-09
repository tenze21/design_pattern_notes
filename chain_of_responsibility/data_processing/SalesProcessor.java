import java.util.ArrayList;
import java.util.List;

// Client
public class SalesProcessor {
  public static void main(String[] args) {
    Validator validator = new Validator();
    DataWasher dataWasher = new DataWasher();
    Reporter reporter = new Reporter();

    validator.setNextHandler(dataWasher).setNextHandler(reporter);

    // Sample call records
    List<CallRecord> records = new ArrayList<>();

    records.add(new CallRecord(
        new Customer("Alice", "Smith",
            new Address("123 Main St", "Denver", "CO", "80203"),
            "303-555-0101", "alice@example.com"),
        new Agent("A01", new Address("1 Corp Ave", "Denver", "CO", "80202")),
        "Interested in product X"));

    records.add(new CallRecord(
        new Customer("Bob", "Jones",
            new Address("", "Seattle", "WA", "98101"), // missing street → invalid
            "206-555-0199", "bob@example.com"),
        new Agent("A02", new Address("2 Biz Blvd", "Seattle", "WA", "98100")),
        "Asked about pricing"));

    records.add(new CallRecord(
        new Customer("Carol", "White",
            new Address("99 Oak Rd", "Austin", "TX", "73301"),
            "512-555-0155", ""), // missing email → invalid
        new Agent("A01", new Address("1 Corp Ave", "Denver", "CO", "80202")),
        "Requested demo"));

    records.add(new CallRecord(
        new Customer("David", "Brown",
            new Address("7 Pine St", "Austin", "TX", "73344"),
            "512-555-0177", "david@example.com"),
        new Agent("A03", new Address("3 Work St", "Austin", "TX", "73301")),
        "Follow-up call"));
    
    // Pass each record through the chain of processors
    System.out.println("========= PROCESSING CALL RECORDS =========\n");
    for(CallRecord record: records){
      validator.handle(record);
    }

    reporter.generateReport();
  }
}
