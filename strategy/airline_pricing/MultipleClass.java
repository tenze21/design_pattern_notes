import java.util.List;

public class MultipleClass implements Model {
  @Override
  public long getRevenue(List<Flight> flights){
    long total=0;
    for(Flight flight: flights){
      int passengers= flight.getNbrOfPassengers();
      int firstClass= passengers / 10;
      int businessClass= passengers / 5;
      int coach= passengers - firstClass - businessClass;

      long revenue= (long)(firstClass * BASE_PRICE * 4) + (long)(businessClass * BASE_PRICE * 1.5) + (long)(coach * BASE_PRICE * 0.75);
      long profit= (long)(revenue - FIXED_COST * 1.2);
      total+=profit;
    }
    return total;
  }
}
