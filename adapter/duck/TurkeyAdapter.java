/*
  Target: duck
  Adaptee: turkey
  The client is aware of only the Duck class, so TurkeyAdapter wraps the the Turkey class's methods with Duck's methods.
  The adapter class inherits the targets and composes the adaptee
*/

// TURKEY --> DUCK
public class TurkeyAdapter implements Duck {
  Turkey turkey;
  public TurkeyAdapter(Turkey turkey){
    this.turkey= turkey;
  }

  @Override
  public void quack(){
    turkey.gobble();
  }

  @Override
  public void fly(){
    for(int i=0; i<5; ++i){
      turkey.fly();
    }
  }
}
