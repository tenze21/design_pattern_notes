public class Address {
  private String streetAddress;
  private String city;
  private String state;
  private String zipCode;

  public Address(String streetAddr, String city, String state, String zipCode) {
    this.streetAddress = streetAddr;
    this.city = city;
    this.state = state;
    this.zipCode = zipCode;
  }

  public boolean isComplete() {
    return isNonEmpty(streetAddress) && isNonEmpty(city) && isNonEmpty(state) && isNonEmpty(zipCode);
  }

  private boolean isNonEmpty(String str) {
    return str != null && !str.trim().isEmpty();
  }

  public String getState() {
    return state;
  }

  @Override
  public String toString() {
    return streetAddress + ", " + city + ", " + state + " " + zipCode;
  }
}