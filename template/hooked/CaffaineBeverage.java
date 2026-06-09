public abstract class CaffaineBeverage {
  final void prepareRecipe(){
    boilWater();
    brew();
    pourInCup();
    if(customerWantsCodiments()){
      addCodiments();
    }
  }

  abstract void brew();
  abstract void addCodiments();

  public final void boilWater(){
    System.out.println("Boiling water...");
  }

  public final void pourInCup(){
    System.out.println("Pouring in cup...");
  }

  // A hook is a method that is declared in the abstract class, but only given an empty or default implementation.
  // hook method, can be left empty or provide a default implementation. 
  public boolean customerWantsCodiments(){
    return true;
  }
}
