public class RoleCheck extends Handlerextend {
  Database database;

  public RoleCheck(Database db){
    this.database= db;
  }

  @Override
  public boolean handle(String username, String password){
    if(username.equals("admin_username")){
      System.out.println("Loading Admin page...");
      return true;
    }
    System.out.println("Loading default page...");
    return handleNext(username, password);
  }
}
