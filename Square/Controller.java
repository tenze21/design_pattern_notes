public class Controller{
  private Command undoCommand;
  private CreateCommand createCommand;
  private MoveRightCommand moveRightCommand;
  private ScaleCommand scaleCommand;

  public Controller(CreateCommand createCommand, MoveRightCommand moveRightCommand, ScaleCommand scaleCommand){
    undoCommand= new NoCommand();
    this.createCommand= createCommand;
    this.moveRightCommand= moveRightCommand;
    this.scaleCommand= scaleCommand; 
  }

  public void executeCommand(String commandStr){
    if(commandStr.startsWith("Create")){
      createCommand.execute(commandStr);
      undoCommand= createCommand;
    }else if(commandStr.startsWith("Move")){
      moveRightCommand.execute(commandStr);
      undoCommand= moveRightCommand;
    }else if(commandStr.startsWith("Scale")){
      scaleCommand.execute(commandStr);
      undoCommand= scaleCommand;
    }else{
      throw new IllegalArgumentException("Unknown command passed");
    }
  }

  public void executeUndo(){
    undoCommand.undo();
  }
}