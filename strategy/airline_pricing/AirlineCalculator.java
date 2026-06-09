import java.util.List;

public class AirlineCalculator {
  Model model;

  public AirlineCalculator(Model model) {
    this.model = model;
  }

  public void setModel(Model model) {
    this.model = model;
  }

  public long calculateRevenue(List<Flight> flights) {
    return model.getRevenue(flights);
  }

  public static void main(String[] args) {
    List<Flight> flights = List.of(
        new Flight("AA101", 180),
        new Flight("AA202", 220),
        new Flight("AA303", 95),
        new Flight("AA404", 310)
    );

    AirlineCalculator calc= new AirlineCalculator(new SinglePrice());

    String[] names= {"SinglePrice", "TwoClasses", "MultipleClasses"};
    Model[] models= {new SinglePrice(), new TwoClasses(), new MultipleClass()};

    for(int i=0; i<models.length; ++i){
      calc.setModel(models[i]);
      System.out.println("Model: " + names[i]);
      long total= calc.calculateRevenue(flights);
      System.out.println("TOTAL REVENUE: " + total);
    }
  }
}
