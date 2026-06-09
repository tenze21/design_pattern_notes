import java.util.*;

abstract class Pizza{
  String name;
  String dough;
  String sauce;
  List<String> toppings= new ArrayList<>();
  void prepare(){
    System.out.println("Preparing " + name);
    System.out.println("Tossing dough...");
    System.out.println("Adding sauce...");
    System.out.println("Adding toppings: ");
    for(String topping: toppings){
      System.out.println("  " + topping);
    }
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

class NYStyleCheesePizza extends Pizza{
  public NYStyleCheesePizza(){
    name= "NY style sauce and cheese pizza.";
    dough= "Thin crust dough";
    sauce= "Marinara sauce";
    toppings.add("Grated regiano cheese");  
  }
}

class ChicagoStyleCheesePizza extends Pizza{
  public ChicagoStyleCheesePizza(){
    name="Chicago style deep dish cheese pizza";
    dough= "Extra thick crust dough";
    sauce= "Plum tomato sauce";
    toppings.add("Shredded mozarila cheese");
  }

  @Override
  void cut(){
    System.out.println("Cutting into square slices");
  }
}

class NYStyleVeggiePizza extends Pizza {

	public NYStyleVeggiePizza() {
		name = "NY Style Veggie Pizza";
		dough = "Thin Crust Dough";
		sauce = "Marinara Sauce";
 
		toppings.add("Grated Reggiano Cheese");
		toppings.add("Garlic");
		toppings.add("Onion");
		toppings.add("Mushrooms");
		toppings.add("Red Pepper");
	}
}

class ChicagoStyleVeggiePizza extends Pizza {
	public ChicagoStyleVeggiePizza() {
		name = "Chicago Deep Dish Veggie Pizza";
		dough = "Extra Thick Crust Dough";
		sauce = "Plum Tomato Sauce";
 
		toppings.add("Shredded Mozzarella Cheese");
		toppings.add("Black Olives");
		toppings.add("Spinach");
		toppings.add("Eggplant");
	}
  
  @Override
	void cut() {
		System.out.println("Cutting the pizza into square slices");
	}
}

class NYStylePepperoniPizza extends Pizza {

	public NYStylePepperoniPizza() {
		name = "NY Style Pepperoni Pizza";
		dough = "Thin Crust Dough";
		sauce = "Marinara Sauce";
 
		toppings.add("Grated Reggiano Cheese");
		toppings.add("Sliced Pepperoni");
		toppings.add("Garlic");
		toppings.add("Onion");
		toppings.add("Mushrooms");
		toppings.add("Red Pepper");
	}
}

class ChicagoStylePepperoniPizza extends Pizza {
	public ChicagoStylePepperoniPizza() {
		name = "Chicago Style Pepperoni Pizza";
		dough = "Extra Thick Crust Dough";
		sauce = "Plum Tomato Sauce";
 
		toppings.add("Shredded Mozzarella Cheese");
		toppings.add("Black Olives");
		toppings.add("Spinach");
		toppings.add("Eggplant");
		toppings.add("Sliced Pepperoni");
	}
  
  @Override
	void cut() {
		System.out.println("Cutting the pizza into square slices");
	}
}

class DepenpentPizzaStore{
  public Pizza createPizza(String style, String type){
    Pizza pizza= null;
    if(style.equals("NY")){
      switch(type){
        case "cheese" -> {pizza= new NYStyleCheesePizza();}
        case "veggie" -> {pizza= new NYStyleVeggiePizza();}
        case "pepperoni" -> {pizza= new NYStylePepperoniPizza();}
        default -> {throw new IllegalArgumentException("Invalid pizza type");}
      }
    }else if(style.equals("chicago")){
      switch(type){
        case "cheese" -> {pizza= new ChicagoStyleCheesePizza();}
        case "veggie" -> {pizza= new ChicagoStyleVeggiePizza();}
        case "pepperoni" -> {pizza= new ChicagoStylePepperoniPizza();}
        default -> {throw new IllegalArgumentException("Invalid pizza type");}
      }
    }else{
      throw new IllegalArgumentException("Invalid pizza stype passed");
    }
    pizza.prepare();
    pizza.bake();
    pizza.cut();
    pizza.box();
    return pizza;
  }
}
