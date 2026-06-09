public class Square{
  private int sideLength;
  private int right;

  public Square(int sideLength, int right){
    this.sideLength= sideLength;
    this.right= right;
  }

  public void setSideLength(int length){
    this.sideLength= length;
  }

  public void setRight(int pos){
    this.right= pos;
  }

  public int getSideLength(){
    return sideLength;
  }

  public int getRight(){
    return right;
  }

  @Override
  public String toString(){
    return sideLength + "x" + sideLength + "Square" + "right: " +  right; 
  }
}
