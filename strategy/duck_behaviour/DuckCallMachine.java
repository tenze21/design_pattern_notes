public class DuckCallMachine{
  QuackBehaviour quackBehaviour;
  public DuckCallMachine(){
    quackBehaviour = new DuckCall();
  }

  public void quack(){
    quackBehaviour.quack();
  }
}