import java.util.List;

public interface  Model {
  final long BASE_PRICE= 300;
  final long FIXED_COST= 50000;
  
  long getRevenue(List<Flight> flights);
}
