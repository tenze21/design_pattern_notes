public class Main {
  public static void main(String[] args) {
    Database db= new Database();
    Handlerextend handler= new ValidateUsername(db).setNextHandler(new ValidatePassword(db)).setNextHandler(new RoleCheck(db));

    AuthService authService= new AuthService(handler);
    authService.logIn("user_username", "pass123");
  }
}
