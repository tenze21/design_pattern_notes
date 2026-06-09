// Displays updated data to the standard output.
public class StdOut implements Observer, DisplayElement{
  NameList nameList;
  public StdOut(NameList nameList){
    this.nameList= nameList;
    nameList.registerObserver(this);
  }

  @Override
  public void update(){
    display();
  }

  @Override
  public void display(){
    int nbr=1;
    for(String name: nameList.names){
      System.out.println(nbr++ + ". " + name);
    }
  }
}