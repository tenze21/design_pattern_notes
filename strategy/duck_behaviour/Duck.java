public abstract class Duck {
  FlyBehaviour flyBehaviour;
  QuackBehaviour quackBehaviour;

  public void setFlyBehaviour(FlyBehaviour fb){
    flyBehaviour = fb;
  }
  public void setQuackBehaviour(QuackBehaviour qb){
    quackBehaviour = qb;
  }
  public void swim(){
    System.out.println("Swimming...");
  }
  public void performQuack(){
    quackBehaviour.quack();
  }
  public void performFly(){
    flyBehaviour.fly();
  }
  public abstract void display();
}
