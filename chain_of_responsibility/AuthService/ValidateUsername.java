public class ValidateUsername extends Handlerextend {
  private final Database database;

  public ValidateUsername(Database db){
    this.database=db;
  }

  @Override
  public boolean handle(String username, String password){
    if(!database.isUserValid(username)){
      System.err.println("User with " + username + " does not exist.");
      return false;
    }
    return handleNext(username, password);
  }
}
