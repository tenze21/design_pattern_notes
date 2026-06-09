public class Flight {
  private int nbrOfPassengers;
  private String flightId;

  public Flight(String id, int nbr){
    this.nbrOfPassengers= nbr;
    this.flightId= id;
  }

  public int getNbrOfPassengers(){
    return nbrOfPassengers;
  }

  public String getFlightId(){
    return flightId;
  }
}
