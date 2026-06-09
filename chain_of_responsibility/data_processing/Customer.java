public class Customer {
  private String firstName, lastName, phone, email;
  private Address address;

  public Customer(String fname, String lname, Address addr, String phone, String email) {
    this.firstName = fname;
    this.lastName = lname;
    this.address = addr;
    this.phone = phone;
    this.email = email;
  }

  public String getFullName() {
    return firstName + " " + lastName;
  }

  public Address getAddress() {
    return address;
  }

  public String getPhone() {
    return phone;
  }

  public String getEmail() {
    return email;
  }
}
