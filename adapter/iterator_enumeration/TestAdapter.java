import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

public class TestAdapter {
  public static void main(String[] args) {
    List<Integer> arr= new ArrayList<>();
    arr.add(1);
    arr.add(2);
    arr.add(3);
    arr.add(4);
    arr.add(5);
    arr.add(6);
    arr.add(7);

    Iterator<Integer> it= arr.iterator();
    Enumeration<Object> iteratorAdapter= new IteratorEnumeration(it);
    System.out.println(iteratorAdapter.hasMoreElements());
    System.out.println(iteratorAdapter.nextElement());
    System.out.println(iteratorAdapter.nextElement());
  }
}
