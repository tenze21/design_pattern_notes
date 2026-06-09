public class Main{
  public static void main(String[] args) {
      NameList nameList= new NameList();
      StdOut stdOut= new StdOut(nameList);

      nameList.addName("Tenzin Choda");
      System.out.println("============================================================================");
      nameList.addName("Tshering Yangchen");
      System.out.println("============================================================================");
      nameList.addName("Pema");
      System.out.println("============================================================================");
      nameList.addName("Wangdi");
      System.out.println("============================================================================");
      nameList.addName("Kinley Dorji");
      System.out.println("============================================================================");
      nameList.removeName("Kinley Dorji");
  }
}