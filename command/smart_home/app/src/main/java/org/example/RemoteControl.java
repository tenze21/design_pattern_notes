package org.example;

// INVOKER
public class RemoteControl {
  // holds all the on commands
  Command[] onCommands;
  // holds all the off commands
  Command[] offCommands;
  // holds the last command executed, which is used for undoing the last command
  Command undoCommand;

  public RemoteControl(){
    onCommands= new Command[7];
    offCommands= new Command[7];

    Command noCommand= new NoCommand();
    for(int i=0; i<7; ++i){
      onCommands[i]= noCommand;
      offCommands[i]= noCommand;
    }
    undoCommand= noCommand;
  }

  // Allows the client to set the command objects for each slot.
  public void setCommand(int slot, Command onCommand, Command offCommand){
    onCommands[slot]= onCommand;
    offCommands[slot]= offCommand;
  }

  // When a button is pressed, the remote control calls the execute method of the corresponding command object.
  public void onButtonWasPressed(int slot){
    onCommands[slot].execute();
    undoCommand= onCommands[slot];
  }

  // When the off button is pressed, the remote control calls the execute method of the corresponding command object.
  public void offButtonWasPressed(int slot){
    offCommands[slot].execute();
    undoCommand= offCommands[slot];
  }

  // When the undo button is pressed, the remote control calls the undo method of the last executed command.
  public void undoButtonWasPressed(){
    undoCommand.undo();
  }

  public String toString() {
		StringBuffer stringBuff = new StringBuffer();
		stringBuff.append("\n------ Remote Control -------\n");
		for (int i = 0; i < onCommands.length; i++) {
			stringBuff.append("[slot " + i + "] " + onCommands[i].getClass().getName()
				+ "    " + offCommands[i].getClass().getName() + "\n");
		}
		return stringBuff.toString();
	}
}