import java.util.Arrays;

/**
 * The java Arrays.sort() method is a real world example of the template method pattern. It defines the skeleton of the sorting algorithm, 
 * but defers the actual comparison of elements to the compareTo() method of the objects being sorted. The compareTo() method is a primitive 
 * operation that is implemented by the classes of the objects being sorted, and it determines how the elements are compared and sorted. 
 * This allows for flexibility in sorting different types of objects without changing the overall sorting algorithm.
 */
public class DuckSortTestDrive {
  public static void main(String[] args) {
    Duck[] ducks={new Duck("Duffy", 8), new Duck("Dewey", 2), new Duck("Howard", 7), new Duck("louie", 2), new Duck("Donald", 10), new Duck("Huey", 2)};

    System.out.println("Before sorting");
    display(ducks);

    Arrays.sort(ducks);
    System.out.println("After sorting");
    display(ducks);
  }

  public static void display(Duck[] ducks){
    for(Duck duck: ducks){
      System.out.println(duck);
    }
  }
}
