// Notifies registered observers on any change to it's state
public interface Subject{
  void registerObserver(Observer o);
  void removeObserver(Observer o);
  // Calls the update mehtod on observers
  void notifyObservers();
}