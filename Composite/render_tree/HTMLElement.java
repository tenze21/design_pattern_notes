import java.util.ArrayList;
import java.util.List;

/** 
 * @implNote represents composite nodes like <body>, <div> etc.
*/
public class HTMLElement extends HTMLComponent {
  // holds child nodes
  private List<HTMLComponent> children= new ArrayList<>();

  public HTMLElement(String tag){
    super(tag);
  }

  @Override
  public void addChild(HTMLComponent child){
    children.add(child);
  }

  /**
   * @implNote recursively calls paint on child nodes 
  */
  @Override
  public void paint(String indent){
    System.out.println(indent + "<" + tag + attributeString() + ">");
    for(HTMLComponent child: children){
      child.paint(indent + " ");
    }
    System.out.println(indent + "</" + tag + ">");
  }
}
