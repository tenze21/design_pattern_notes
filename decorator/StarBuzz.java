abstract class Beverage{
  public enum Size{TALL, GRANDE, VENTI};

  Size size = Size.TALL;
  String description = "Unknown beverage";
  public String getDescription(){
    return description;
  }

  public void setSize(Size size){
    this.size= size;
  }

  public Size getSize(){
    return this.size;
  }

  public abstract double cost();
}

abstract class CodimentDecorator extends Beverage{
  Beverage beverage;

  @Override
  public abstract String getDescription();
}

class DarkRoast extends Beverage{
  public DarkRoast(){
    description = "Dark roast";
  }
  
  @Override
  public double cost(){
    return 0.99;
  }
}

class Espresso extends Beverage{
  public Espresso(){
    description = "Espresso";
  }

  @Override
  public double cost(){
    return 1.99;
  }
}

class Decaf extends Beverage{
  public Decaf(){
    description = "Decaf";
  }

  @Override
  public double cost(){
    return 1.05;
  }
}

class HouseBlend extends Beverage{
  public HouseBlend(){
    description = "House Blend";
  }

  @Override
  public double cost(){
    return 0.89;
  }
}

class Mocha extends CodimentDecorator{
  public Mocha(Beverage beverage){
    this.beverage= beverage;
  }

  @Override
  public String getDescription(){
    return beverage.getDescription() + ", Mocha";
  }

  @Override
  public double cost(){
    return beverage.cost() + 0.20;
  }
}

class Soy extends CodimentDecorator{
  public Soy(Beverage beverage){
    this.beverage= beverage;
  }

  @Override
  public String getDescription(){
    return beverage.getDescription() + ", Soy";
  }

  @Override
  public double cost(){
      return switch (this.beverage.getSize()) {
          case Beverage.Size.TALL -> beverage.cost() + 0.10;
          case Beverage.Size.GRANDE -> beverage.cost() + 0.15;
          case Beverage.Size.VENTI -> beverage.cost() + 0.20;
          default -> 0.00;
      };
  }
}

class Whip extends CodimentDecorator{
  public Whip(Beverage beverage){
    this.beverage= beverage;
  }

  @Override
  public String getDescription(){
    return beverage.getDescription() + ", Whip";
  }

  @Override
  public double cost(){
    return beverage.cost() + 0.10;
  }
}

public class StarBuzz{
  public static void main(String[] args) {
    Beverage darkRoast = new DarkRoast();
    System.out.println(darkRoast.getDescription() + " $" + darkRoast.cost());
    Beverage espresso = new Espresso();
    espresso.setSize(Beverage.Size.GRANDE);
    espresso = new Soy(espresso);
    // espresso = new Mocha(espresso);
    // espresso = new Whip(espresso);
    System.out.println(espresso.getDescription() + " $" + espresso.cost());
  }
}