import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Coffee extends CaffaineBeverage {
  public void brew(){
    System.out.println("Dripping coffee through filter");
  }

  public void addCodiments(){
    System.out.println("Adding sugar and Milk");
  }

  @Override
  public boolean customerWantsCodiments(){
    String answer= getUserInput();
    if(answer.toLowerCase().startsWith("y")){
      return true;
    }else {
      return false;
    }
  }

  private String getUserInput(){
    String answer= null;

    System.out.print("Would you like milk and sugar with your coffee (y/n)? ");
    try (BufferedReader in= new BufferedReader(new InputStreamReader(System.in))) {
      try {
        answer= in.readLine();
      } catch (IOException ioe) {
        System.err.println("IO error while trying to read answer");
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }

    if(answer == null){
      return "no";
    }

    return answer;
  }
}
