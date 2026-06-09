public class CallRecord {
  private Customer customer;
  private Agent agent;
  private String requestInformation;
  private boolean isValid= false;
  private boolean isASalesLead= false;

  public CallRecord(Customer customer, Agent agent, String requestInformation) {
    this.customer = customer;
    this.agent = agent;
    this.requestInformation = requestInformation;
  }

  public Customer getCustomer() {
    return customer;
  }

  public boolean isValid() {
    return isValid;
  }

  public void setValid(boolean v) {
    isValid = v;
  }

  public boolean isASalesLead() {
    return isASalesLead;
  }

  public void setASalesLead(boolean s) {
    isASalesLead = s;
  }

  @Override
  public String toString() {
    return "CallRecord[customer=" + customer.getFullName()
        + ", valid=" + isValid + ", salesLead=" + isASalesLead + "]";
  }
}