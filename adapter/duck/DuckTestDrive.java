public class DuckTestDrive {
  public static void main(String[] args) {
    Duck duck= new MallardDuck();
    Turkey turkey= new WildTurkey();

    Duck turkeyAdapter= new TurkeyAdapter(turkey);
    System.out.println("The turkey says...\n");
    turkey.gobble();
    turkey.fly();

    System.out.println("The duck says...\n");
    testDuck(duck);

    System.out.println("The turkey adapter says...\n");
    testDuck(turkeyAdapter);
  }
  static void testDuck(Duck duck){
    duck.quack();
    duck.fly();
  }
}
