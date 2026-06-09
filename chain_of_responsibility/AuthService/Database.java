import java.util.HashMap;
import java.util.Map;

public class Database {
  Map<String, String> users;

  public Database(){
    users= new HashMap<>();
    users.put("admin_username", "admin123");
    users.put("user_username", "pass123");
  }

  public boolean isUserValid(String username){
    return users.containsKey(username);
  }

  public boolean isPasswordValid(String username, String password){
    return users.get(username).equals(password);
  }
}
