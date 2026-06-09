package org.example;

/**
 * All command objects implement the Command interface, which has an execute method and an undo method.
 * Command objects encapsulate the receiver object on which the action is performed. 
 */
public interface Command{
  // The execute method calls the method that executes a specific action on the receiver object. 
  void execute();
  // The undo method calls the method that undoes the action performed by the execute method.
  void undo();
}
