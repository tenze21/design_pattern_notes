// All road states implement this interface
public interface RoadState {
  int steer(String d);
  int brake();
  int accelerate();
  String getName();
}
