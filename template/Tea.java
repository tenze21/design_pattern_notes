import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Tea extends CaffaineBeverage {
  public void brew(){
    System.out.println("Steeping the tea");
  }  

  public void addCodiments(){
    System.out.println("Adding lemon");
  }
}
