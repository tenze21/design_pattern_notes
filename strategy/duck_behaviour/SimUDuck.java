public class SimUDuck{
  public static void main(String[] args) {
    Duck mallardDuck = new MallardDuck();
    mallardDuck.display();
    mallardDuck.performFly();
    mallardDuck.performQuack();
    Duck redHeadDuck = new RedHeadDuck();
    redHeadDuck.display();
    redHeadDuck.performFly();
    redHeadDuck.performQuack();
    Duck rubberDuck = new RubberDuck();
    rubberDuck.display();
    rubberDuck.performFly();
    rubberDuck.performQuack();
    Duck woodenDuck = new WoodenDuck();
    woodenDuck.display();
    woodenDuck.performFly();
    woodenDuck.performQuack();

    Duck modelDuck = new ModelDuck();
    modelDuck.performFly();
    modelDuck.setFlyBehaviour(new FlyRocketPowered());
    modelDuck.performFly();
  }
} 