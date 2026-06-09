/*
  The template method pattern defines the skeleton of an algoritm in a method, deferring some steps to subclasses. 
  Template method lets subclasses redefine certain steps of an algorithm without changing the steps of an algorithm. 
*/

// An abstract class holds the template method and is meant to be subclassed by classes that provide implementations of the operations.
public abstract class CaffaineBeverage {
  // The template method, it's declared as final so that subclasses can't rework the sequence of steps in the algorithm.
  // It serves as a template for an algorithm for making caffeinated beverages
  final void prepareRecipe(){
    boilWater();
    brew(); // primitive operation
    pourInCup();
    addCodiments();//primitive operation
  }

  // Subclasses provide their own implementation of some methods
  abstract void brew();
  abstract void addCodiments();

  // The concrete operations are the onces whose implementation remains same across subclasses
  // Concrete methods can be overriden by subclasses or you can prevent subclasses from overriding it by declaring them as final
  final void boilWater(){
    System.out.println("Boiling water");
  }

  final void pourInCup(){
    System.out.println("pouring into cup");
  }
}
