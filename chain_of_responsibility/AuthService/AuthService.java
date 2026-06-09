public class AuthService {
  private Handlerextend handler;

  public AuthService(Handlerextend h){
    this.handler= h;
  }

  public boolean logIn(String username, String password){
    if(handler.handle(username, password)){
      System.out.println("Login successful");
      return true;
    }
    return false;
  }
}
