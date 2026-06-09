// Concrete state
public class RegularState implements RoadState {
  @Override
  public int steer(String d){
    return 5;
  }

  @Override
  public int accelerate(){
    return 9;
  }

  @Override
  public int brake(){
    return 8;
  }

  @Override
  public String getName(){
    return "Regular";
  }
}
