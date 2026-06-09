public class CreateCommand implements Command{
  Square square;
  public CreateCommand(Square sqr){
    this.square= sqr;
  }

  @Override
  public void execute(String commandStr){
    int length= Integer.parseInt(commandStr.split(" ")[1]);
    square.setSideLength(length);
    System.out.println("Created " + square.getSideLength() + "x" + square.getSideLength() + " square");
  }

  @Override
  public void undo(){
    square.setSideLength(0);
    System.out.println("Square destroyed");
  }
}