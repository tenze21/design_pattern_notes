public class DuckAdapter implements Turkey {
  Duck duck;
  public Duck(Duck duck){
    this.duck= duck;
  }

  @Override
  public void gobble(){
    duck.quack();
  }

  @Override
  public void fly(){
    duck.fly();
  }
}
