import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

// The subject, holds the name list and notifies observers on any change to the data 
public class NameList implements Subject{
  protected Set<String> names;
  private final List<Observer> observers;

  public NameList(){
    this.names= new TreeSet<>();
    this.observers= new ArrayList<>();
  }

  @Override
  public void registerObserver(Observer o){
    observers.add(o);
  }

  @Override
  public void removeObserver(Observer o){
    observers.remove(o);
  }

  @Override
  public void notifyObservers(){
    for(Observer observer: observers){
      observer.update();
    }
  }

  public void dataChanged(){
    notifyObservers();
  }

  public void addName(String name){
    names.add(name);
    dataChanged();
  }

  public void removeName(String name){
    names.remove(name);
    dataChanged();
  }
}