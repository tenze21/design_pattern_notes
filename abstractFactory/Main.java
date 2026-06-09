

interface Dough {
	public String toString();
}

interface Clams {
	public String toString();
}

interface Sauce {
	public String toString();
}

interface Veggies {
	public String toString();
}

interface Cheese {
	public String toString();
}

interface Pepperoni {
	public String toString();
}

class BlackOlives implements Veggies {

	public String toString() {
		return "Black Olives";
	}
}

class Eggplant implements Veggies {

	public String toString() {
		return "Eggplant";
	}
}

class FreshClams implements Clams {

	public String toString() {
		return "Fresh Clams from Long Island Sound";
	}
}

class FrozenClams implements Clams {

	public String toString() {
		return "Frozen Clams from Chesapeake Bay";
	}
}

class Garlic implements Veggies {

	public String toString() {
		return "Garlic";
	}
}

class MarinaraSauce implements Sauce {
	public String toString() {
		return "Marinara Sauce";
	}
}

class MozzarellaCheese implements Cheese {

	public String toString() {
		return "Shredded Mozzarella";
	}
}

class Mushroom implements Veggies {

	public String toString() {
		return "Mushrooms";
	}
}

class Onion implements Veggies {

	public String toString() {
		return "Onion";
	}
}

class ParmesanCheese implements Cheese {

	public String toString() {
		return "Shredded Parmesan";
	}
}

class PlumTomatoSauce implements Sauce {
	public String toString() {
		return "Tomato sauce with plum tomatoes";
	}
}

class RedPepper implements Veggies {

	public String toString() {
		return "Red Pepper";
	}
}

class ReggianoCheese implements Cheese {

	public String toString() {
		return "Reggiano Cheese";
	}
}

class SlicedPepperoni implements Pepperoni {

	public String toString() {
		return "Sliced Pepperoni";
	}
}

class Spinach implements Veggies {

	public String toString() {
		return "Spinach";
	}
}

class ThickCrustDough implements Dough {
	public String toString() {
		return "ThickCrust style extra thick crust dough";
	}
}

class ThinCrustDough implements Dough {
	public String toString() {
		return "Thin Crust Dough";
	}
}

// The abstract factory
interface PizzaIngredientFactory{
  Dough createDough();
  Sauce createSauce();
  Cheese createCheese();
  Veggies[] createVeggies();
  Pepperoni createPepperoni();
  Clams createClam();
}

// Concrete factory
class NYPizzaIngredientFactory implements PizzaIngredientFactory{
  public Dough createDough() {
		return new ThinCrustDough();
	}
 
	public Sauce createSauce() {
		return new MarinaraSauce();
	}
 
	public Cheese createCheese() {
		return new ReggianoCheese();
	}
 
	public Veggies[] createVeggies() {
		Veggies veggies[] = { new Garlic(), new Onion(), new Mushroom(), new RedPepper() };
		return veggies;
	}
 
	public Pepperoni createPepperoni() {
		return new SlicedPepperoni();
	}

	public Clams createClam() {
		return new FreshClams();
	}
}

// Concrete factory
class ChicagoPizzaIngredientFactory implements PizzaIngredientFactory {
	public Dough createDough() {
		return new ThickCrustDough();
	}

	public Sauce createSauce() {
		return new PlumTomatoSauce();
	}

	public Cheese createCheese() {
		return new MozzarellaCheese();
	}

	public Veggies[] createVeggies() {
		Veggies veggies[] = { new BlackOlives(), 
		                      new Spinach(), 
		                      new Eggplant() };
		return veggies;
	}

	public Pepperoni createPepperoni() {
		return new SlicedPepperoni();
	}

	public Clams createClam() {
		return new FrozenClams();
	}
}

abstract class Pizza{
  String name;
  Dough dough;
  Sauce sauce;
  Veggies veggies[];
  Cheese cheese;
  Pepperoni pepperoni;
  Clams clam;

	/**
	 * The `prepare()` method is defined as abstract and is implemented by the concrete pizza classes and collects 
	 * ingredients from the needed for the pizza from the ingredient factory.
	 */
  abstract void prepare();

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
	public void setName(String name){
		this.name= name;
	}

	public String toString() {
		StringBuffer result = new StringBuffer();
		result.append("---- " + name + " ----\n");
		if (dough != null) {
			result.append(dough.toString());
			result.append("\n");
		}
		if (sauce != null) {
			result.append(sauce.toString());
			result.append("\n");
		}
		if (cheese != null) {
			result.append(cheese.toString());
			result.append("\n");
		}
		if (veggies != null) {
			for (int i = 0; i < veggies.length; i++) {
				result.append(veggies[i].toString());
				if (i < veggies.length-1) {
					result.append(", ");
				}
			}
			result.append("\n");
		}
		if (clam != null) {
			result.append(clam);
			result.append("\n");
		}
		if (pepperoni != null) {
			result.append(pepperoni.toString());
			result.append("\n");
		}
		return result.toString();
	}
}

/**
 * The `Pizza` classes doesn't care which ingredietnfactory we use just that it's an ingredient factory.
 */
class CheesePizza extends Pizza{
  PizzaIngredientFactory ingredientFactory;
  public CheesePizza(PizzaIngredientFactory ingredientFactory){
    this.ingredientFactory= ingredientFactory;
  }

  public void prepare(){
    System.out.println("Preparing " + this.name);
    this.dough= ingredientFactory.createDough();
    this.sauce= ingredientFactory.createSauce();
    this.cheese= ingredientFactory.createCheese();
  }
}

class VeggiePizza extends Pizza{
  PizzaIngredientFactory ingredientFactory;
  public VeggiePizza(PizzaIngredientFactory ingredientFactory){
    this.ingredientFactory= ingredientFactory;
  }

  public void prepare(){
    System.out.println("Preparing " + this.name);
    this.dough = ingredientFactory.createDough();
		this.sauce = ingredientFactory.createSauce();
		this.cheese = ingredientFactory.createCheese();
		this.veggies = ingredientFactory.createVeggies();
  }
}

class PepperoniPizza extends Pizza {
	PizzaIngredientFactory ingredientFactory;
 
	public PepperoniPizza(PizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
	}
 
	void prepare() {
		System.out.println("Preparing " + this.name);
		this.dough = ingredientFactory.createDough();
		this.sauce = ingredientFactory.createSauce();
		this.cheese = ingredientFactory.createCheese();
		this.veggies = ingredientFactory.createVeggies();
		this.pepperoni = ingredientFactory.createPepperoni();
	}
}

abstract class PizzaStore{
  public Pizza orderPizza(String type){
      Pizza pizza;
      pizza= createPizza(type);
      pizza.prepare();
      pizza.bake();
      pizza.cut();
      pizza.box();
      return pizza;
  }
  abstract Pizza createPizza(String type);
}

class NYPizzaStore extends PizzaStore{
  @Override
  public Pizza createPizza(String type){
		Pizza pizza= null;
		PizzaIngredientFactory ingredientFactory= new NYPizzaIngredientFactory();

    switch(type){
      case "cheese" -> { pizza= new CheesePizza(ingredientFactory); pizza.setName("New York style cheese pizza.");}
      case "veggie" -> { pizza= new VeggiePizza(ingredientFactory); pizza.setName("New York style veggie pizza.");}
      case "pepperoni" -> { pizza= new PepperoniPizza(ingredientFactory); pizza.setName("New York style pepperoni pizza.");}
      default -> {
        throw new IllegalArgumentException("unknown pizza type passed!");
      }
    }
		return pizza;
  }
} 

class ChicagoPizzaStore extends PizzaStore{
  @Override
  public Pizza createPizza(String type){
		Pizza pizza=null;
		PizzaIngredientFactory ingredientFactory= new ChicagoPizzaIngredientFactory();

    switch(type){
      case "cheese" -> { pizza= new CheesePizza(ingredientFactory); pizza.setName("Chicago style cheese pizza.");}
      case "veggie" -> { pizza= new VeggiePizza(ingredientFactory); pizza.setName("Chicago style veggie pizza.");}
      case "pepperoni" -> { pizza= new PepperoniPizza(ingredientFactory); pizza.setName("Chicago style pepperoni pizza.");}
      default -> {
        throw new IllegalArgumentException("unknown pizza type passed!");
      }
    }
		return pizza;
  }
}

public class Main{
  public static void main(String[] args) {
      PizzaStore nyPizzaStore= new NYPizzaStore();
			Pizza cheesePizza= nyPizzaStore.orderPizza("cheese");
			System.out.println(cheesePizza.toString()); 

			PizzaStore chicagoPizzaStore= new ChicagoPizzaStore();
			Pizza veggiePizza= chicagoPizzaStore.orderPizza("veggie");
			System.out.println(veggiePizza.toString()); 
  }
}