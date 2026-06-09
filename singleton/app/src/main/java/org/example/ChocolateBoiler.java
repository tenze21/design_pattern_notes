package org.example;

public class ChocolateBoiler{
  private boolean empty;
  private boolean boiled;

  /**
   The volatile keyword in Java is a non-access modifier that ensures visibility of variable changes across threads by forcing reads and writes to occur directly from main memory rather than thread-local CPU caches. It prevents the compiler and JVM from caching variable values or reordering instructions involving the volatile variable, thereby solving memory visibility issues in multi-threaded environments.
  */
  private volatile static ChocolateBoiler uniqueInstance;

  private ChocolateBoiler(){
    empty=true;
    boiled=false;
  }

  public static ChocolateBoiler getInstance(){
    if(uniqueInstance==null){
      synchronized (ChocolateBoiler.class){
        if(uniqueInstance==null){
          uniqueInstance= new ChocolateBoiler();
        }
      }
    }
    return uniqueInstance;
  }

  public boolean isEmpty(){
    return empty;
  }

  public boolean isBoiled(){
    return boiled;
  }

  public void fill(){
    if(isEmpty()){
      empty=false;
      boiled=false;
    }
  }

  public void drain(){
    if(!isEmpty() && isBoiled()){
      empty=true;
    }
  }

  public void boil(){
    if(!isEmpty() && !isBoiled()){
      boiled= true;
    }
  }
}