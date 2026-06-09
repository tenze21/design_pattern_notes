package org.example;

// NoCommand is a null object that implements the Command interface. It is used to initialize the onCommands and 
// offCommands arrays in the RemoteControl class, so that we don't have to check for null values when executing commands.
public class NoCommand implements Command{
  @Override
  public void execute(){}
  
  @Override
  public void undo(){}
} 