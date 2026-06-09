// All classes interested in subjects data implement this interface 
public interface Observer{
  // called by subject when the data changes
  void update();
}