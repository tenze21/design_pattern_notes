package org.example;

/**
 * Although synchronization ensures a singleton in many cases it does fail in maintaining 
 * singleton when faced with class loading, reflection, and serialization/deserialization.
 * Using an enum to create a singleton class solves these issues.
*/
public enum ChocolateBoilerEnum{
  INSTANCE;
  private boolean empty = true;
  private boolean boiled = false;

  public boolean isEmpty() { return empty; }
    public boolean isBoiled() { return boiled; }

    public void fill() {
        if (isEmpty()) {
            empty = false;
            boiled = false;
            System.out.println("Boiler filled.");
        }
    }

    public void drain() {
        if (!isEmpty() && isBoiled()) {
            empty = true;
            System.out.println("Boiler drained.");
        }
    }

    public void boil() {
        if (!isEmpty() && !isBoiled()) {
            boiled = true;
            System.out.println("Boiler boiled.");
        }
    }
}