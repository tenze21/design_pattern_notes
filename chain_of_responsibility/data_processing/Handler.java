// All handlers in the chain extend Handler abstract class
public abstract class Handler {
  private Handler next;

  // Sets the next handler in line
  public Handler setNextHandler(Handler next){
    this.next= next;
    return next;
  }

  // Concrete handlers overrides this
  public abstract void handle(CallRecord record);
  
  // pass to the next handler if one exist
  protected void handleNext(CallRecord record){
    if(next == null) return;

    next.handle(record);
  }
}
