
/**
 * The Comparable interface provides the compareTo() method, which is a primitive operation that is used by the sorting algorithm to compare objects.
 * By implementing the Comparable interface and providing an implementation of the compareTo() method, the Duck class can be sorted using the Arrays.sort() method, which is a template method that defines the skeleton of the sorting algorithm.
 */
public class Duck implements Comparable<Duck> {
  String name;
  int weight;

  public Duck(String name, int weight){
    this.name= name;
    this.weight= weight;
  }

  public String toString(){
    return this.name + "weighs " + this.weight;
  }

  public int compareTo(Duck otherDuck){
    if(this.weight < otherDuck.weight){
      return -1;
    }else if(this.weight == otherDuck.weight){
      return 0;
    }else{
      return 1;
    }
  }
}
