// concrete state
public class WetState implements RoadState {
  @Override
  public int steer(String d) {
    return 4;
  }

  @Override
  public int accelerate() {
    return 9;
  }

  @Override
  public int brake() {
    return 7;
  }

  @Override
  public String getName(){
    return "Wet";
  }
}
