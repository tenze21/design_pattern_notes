public class Main{
  public static void main(String[] args) {
      Square square= new Square(0, 0);
      CreateCommand createCommand= new CreateCommand(square);
      MoveRightCommand moveRightCommand= new MoveRightCommand(square);
      ScaleCommand scaleCommand= new ScaleCommand(square);

      Controller controller= new Controller(createCommand, moveRightCommand, scaleCommand);

      controller.executeCommand("Create 5");
      controller.executeCommand("Scale 2");
      controller.executeCommand("Move right 3");
      controller.executeUndo();

      // controller.executeCommand("Create 5");
      // controller.executeCommand("Move right 3");
      // controller.executeCommand("Scale 2");
      // controller.executeUndo();

      // controller.executeCommand("Create 5");
      // controller.executeUndo();
  }
}