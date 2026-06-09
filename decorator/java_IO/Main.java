
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

class LowerCaseInputStream extends FilterInputStream{
  public LowerCaseInputStream(InputStream in){
    super(in);
  }

  @Override
  public int read() throws IOException{
    int c = in.read();
    return (c == -1? c : Character.toLowerCase(c));
  }

  @Override
  public int read(byte[] b, int offset, int len) throws IOException {
    int result= in.read(b, offset, len);
    for(int i=offset; i<offset+result; ++i){
      b[i]= (byte)Character.toLowerCase((char)b[i]);
    }
    return result;
  }
}

public class Main{
  public static void main(String[] args) {
      int c;
      try {
          try (InputStream in = new LowerCaseInputStream(new BufferedInputStream(new FileInputStream("test.txt")))) {
              while((c= in.read())>=0){
                  System.out.print((char)c);
              }
              System.out.println("");
          }
      } catch (IOException e) {
        e.printStackTrace();
      }
  }
}