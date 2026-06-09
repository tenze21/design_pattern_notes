// Concrete state
public class IceState implements RoadState {
  @Override
  public int steer(String d) {
    return 1;
  }

  @Override
  public int accelerate() {
    return 3;
  }

  @Override
  public int brake() {
    return 2;
  }

  @Override
  public String getName(){
    return "Ice";
  }
}
