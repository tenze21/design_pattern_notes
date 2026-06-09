public class ScaleCommand implements Command{
  Square square;
  int prevfactor;

  public ScaleCommand(Square sqr){
    this.square= sqr;
    this.prevfactor= 1;
  }

  @Override
  public void execute(String commandStr){
    int factor= Integer.parseInt(commandStr.split(" ")[1]);
    this.prevfactor= factor;
    square.setSideLength(square.getSideLength() * factor);
    System.out.println("Square scaled by " + factor + ", new sidelength is " + square.getSideLength());
  }

  @Override
  public void undo(){
    square.setSideLength(square.getSideLength() / prevfactor);
    System.out.println("Square side length set to: " + square.getSideLength());
  }
}