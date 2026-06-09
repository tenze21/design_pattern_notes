public class MoveRightCommand implements Command{
  Square square;
  int distanceMoved;

  public MoveRightCommand(Square sqr){
     this.square= sqr;
  }

  @Override
  public void execute(String comandStr){
    int pos= Integer.parseInt(comandStr.split(" ")[2]);
    this.distanceMoved= pos;
    square.setRight(square.getRight() + pos);
    System.out.println("Square moved right by " + square.getRight() + " units");
  }

  @Override
  public void undo(){
    square.setRight(square.getRight() - distanceMoved);
    System.out.println("Square moved back to " + square.getRight() + " units " + "right.");
  }
}