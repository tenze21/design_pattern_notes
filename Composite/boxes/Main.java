interface Box {
  double calculatePrice();
}

abstract class Product implements Box{
  protected String title;
  protected Double price;

  public Product(String title, double price){
    this.title= title;
    this.price= price;
  }

  public double getPrice(){
    return this.price;
  }
}

class Book extends Product {
  public Book(String title, Double price){
    super(title, price);
  }

  @Override
  public double calculatePrice(){
    return getPrice();
  }
}

class VideoGame extends Product {
  public VideoGame(String title, double price){
    super(title, price);
  }
  
  @Override
  public double calculatePrice(){
    return getPrice();
  }
}

class DeliveryService {
  private Box box;

  public void setupOrder(Box... boxes){
    this.box= new CompositeBox(boxes);
  }

  public double calculateOrderPrice(){
    return box.calculatePrice();
  }
}

class CompositeBox implements Box {
  private final List<Box> children= new ArrayList<>();
  
  public CompositeBox(Box... boxes){
    children.addAll(Arrays.asList(boxes));
  }

  @Override
  public double calculatePrice(){
    double price=0;
    for(Box box: children){
      price+= box.calculatePrice();
    }
    return price;
  }
}

class DeliveryService {
  private Box box;

  public void setupOrder(Box... boxes){
    this.box= new CompositeBox(boxes);
  }

  public double calculateOrderPrice(){
    return box.calculatePrice();
  }
}

public class Main {
  public static void main(String[] args){
    DeliveryService deliveryService= new DeliveryService();

    deliveryService.setupOrder(
      new CompositeBox(new VideoGame("1", 100.00)),
      new CompositeBox(
        new CompositeBox(
          new Book("2", 200.00),
          new Book("3", 300.00)
        ),
        new CompositeBox(
          new VideoGame("4", 400.00),
          new VideoGame("5", 500.00)
        )
      )
    );

    System.out.println(deliveryService.calculateOrderPrice());
  }
}
