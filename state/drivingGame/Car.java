// The Car is the context. It holds the current state and delegates to it.
// The GUI talks to the Car, never directly to states.
public class Car {
  RoadState currentState;

  public Car(){
    currentState= new RegularState();
  }

  public void setState(RoadState state){
    this.currentState= state;
  }

  public RoadState getCurrentState(){
    return currentState;
  }

  public int pressLeft(){
    return currentState.steer("left");
  }

  public int pressRight(){
    return currentState.steer("right");
  }
  
  public int pressAccel(){
    return currentState.accelerate();
  }

  public int pressBrake(){
    return currentState.brake();
  }
}
