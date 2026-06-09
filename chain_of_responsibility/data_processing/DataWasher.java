// Concrete handler
public class DataWasher extends Handler{
  @Override
  public void handle(CallRecord record){
    record.setASalesLead(true);
    System.out.println("[DataWasher] Processed: " + record.getCustomer().getFullName());
    handleNext(record);
  }
}
