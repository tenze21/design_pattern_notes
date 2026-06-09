public class ValidatePassword extends Handlerextend {
  private final Database database;

  public ValidatePassword(Database db){
    this.database= db;
  }

  @Override
  public boolean handle(String username, String password){
    if(!database.isPasswordValid(username, password)){
      System.err.println("Wrong password");
      return false;
    }
    return handleNext(username, password);
  }
}
