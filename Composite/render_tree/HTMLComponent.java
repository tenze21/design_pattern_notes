import java.util.*;

/** 
 * @implNote All nodes inherit this, this allows for uniform treatment of both composite(HTML elements) and normal(HTML leaf elements) objects 
*/
public abstract class HTMLComponent{
  protected String tag;
  /**
   * holds the HTML nodes attributes
   */
  protected Map<String, String> attributes;

  /**
   * @param tag the HTML tag name 
   */
  public HTMLComponent(String tag){
    this.tag=tag;
    this.attributes= new LinkedHashMap<>();
  }

  public void setAttributes(String key, String value){
    attributes.put(key, value);
  }

  /**
   * @param child HTML node to addas child node.
   * HTML Elements overwrite it to store child nodes
   */
  public void addChild(HTMLComponent child){
    throw new UnsupportedOperationException(tag + "is a leaf -- Cannot have children");
  }

  // prints attributes nicely for display
  protected String attributeString(){
    if(attributes.isEmpty()) return "";
    StringBuilder sb= new StringBuilder();
    attributes.forEach((k,v) -> sb.append(" ").append(k).append("=\"").append(v).append("\""));
    return sb.toString();
  }

  public abstract void paint(String indent);
}