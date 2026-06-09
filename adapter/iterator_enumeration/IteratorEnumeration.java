import java.util.Iterator;
import java.util.Enumeration;

public class IteratorEnumeration implements Enumeration<Object> {
  Iterator<?> iterator;

  public IteratorEnumeration(Iterator it){
    this.iterator= it;
  }
  @Override
  public boolean hasMoreElements(){
    return iterator.hasNext();
  }

  @Override
  public Object nextElement(){
    return iterator.next();
  }
}
