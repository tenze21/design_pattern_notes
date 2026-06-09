import java.util.List;

public class SinglePrice implements Model {
  @Override
  public long getRevenue(List<Flight> flights){
    long total=0;
    for(Flight flight: flights){
      long revenue= (long)flight.getNbrOfPassengers() * BASE_PRICE;
      long profit= revenue - FIXED_COST;
      total+=profit;
    }
    return total;
  }
}
