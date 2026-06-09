public class RedHeadDuck extends Duck{
  public RedHeadDuck(){
    flyBehaviour= new FlyWithWings();
    quackBehaviour = new Quack();
  }
  @Override
  public void display(){
    System.out.println("Red head duck");
  }
}