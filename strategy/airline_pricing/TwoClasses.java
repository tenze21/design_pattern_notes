import java.util.List;

public class TwoClasses implements Model {
  @Override
  public long getRevenue(List<Flight> flights){
    long total=0;
    for(Flight flight: flights){
      int business= flight.getNbrOfPassengers() / 3;
      int coach= flight.getNbrOfPassengers() - business;

      long revenue= (long)(business * BASE_PRICE * 1.5) + (long)(coach * BASE_PRICE * 0.75);
      long profit= (long)(revenue - FIXED_COST * 1.1);
      total+=profit;
    }
    return total;
  }
}
