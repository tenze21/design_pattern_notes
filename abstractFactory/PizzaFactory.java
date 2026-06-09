abstract class Pizza {
  String name;
  void prepare(){
    System.out.println("Preparing " + name);
    System.out.println("Tossing dough...");
    System.out.println("Adding sauce...");
    System.out.println("Adding toppings: ");
  }
  void bake(){
    System.out.println("Bkae for 25 mins at 350");
  }
  void cut(){
    System.out.println("Cut the pizza into diagonal slices");
  }
  void box(){
    System.out.println("Place pizza in official pizza store box");
  }
  public String getName(){
    return name;
  }
}  

class NYCheesePizza extends Pizza{
  public NYCheesePizza(){
    name= "Newyork style cheese pizza";
  }
}

class ChicagoCheesePizza extends Pizza{
  public ChicagoCheesePizza(){
    name= "Chicago style cheese pizza";
  }
}

class NYVeggiePizza extends Pizza{
  public NYVeggiePizza(){
    name= "Newyork veggie pizza";
  }
}

class ChicagoVeggiePizza extends Pizza{
  public ChicagoVeggiePizza(){
    name= "Chicago veggie pizza";
  }
}

abstract class PizzaStore{
  /**
   * Note that the `orderPizza()` method has no idea of which concrete pizza class or PizzaStore class it's dealing with,
   * all it knows is that a `Pizza` has the `prepare()`, `bake()`, `cut()` and `box()` methods. 
   */
  public Pizza orderPizza(String type){
    Pizza pizza= createPizza(type);
    pizza.prepare();
    pizza.bake();
    pizza.cut();
    pizza.box();
    return pizza;
  }
  /**
   * The `createPizza()` is the factory method and is responsible for creating instances of `Pizza`. The subclasses
   * of `PizzaStore` override it to create their own instances of `Pizza`.
   */
  abstract Pizza createPizza(String type);
}

/**
 * Creates instances of New york style pizzas
 */
class NYPizzaStore extends PizzaStore{
  @Override
  public Pizza createPizza(String type){
    switch (type) {
        case "cheese" -> {
            return new NYCheesePizza();
          }
        case "veggie" -> {
            return new NYVeggiePizza();
          }
        default -> throw new IllegalArgumentException("Unknown pizza type");
    }
  }
}

/**
 * Creates instances of Chicago style pizzas
 */
class ChicagoPizzaStore extends PizzaStore{
  @Override
  public Pizza createPizza(String type){
    switch (type) {
        case "cheese" -> {
            return new ChicagoCheesePizza();
          }
        case "veggie" -> {
            return new ChicagoVeggiePizza();
          }
        default -> throw new IllegalArgumentException("Unknown pizza type");
    }
  }
}

public class PizzaFactory{
  public static void main(String[] args) {
      PizzaStore nyPizzaStore= new NYPizzaStore();
      nyPizzaStore.orderPizza("cheese");
  }
}