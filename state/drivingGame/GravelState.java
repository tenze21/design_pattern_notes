// Current state
public class GravelState implements RoadState {
  @Override
  public int steer(String d){
    return 3;
  }

  @Override
  public int accelerate(){
    return 7;
  }

  @Override
  public int brake(){
    return 6;
  }

  @Override
  public String getName(){
    return "Gravel";
  }
}
