

/** 
 * @implNote represents nodes with no children e.g. <img>, text content, etc 
*/
public class HTMLLeaf extends HTMLComponent {
  private String content; // text content or description

  public HTMLLeaf(String tag, String content) {
    super(tag);
    this.content = content;
  }

  @Override
  public void paint(String indent) {
    if (tag.equals("#text")) {
      // Pure text node
      System.out.println(indent + content);
    } else {
      // Self-closing tag like <img />
      System.out.println(indent + "<" + tag + attributeString() + " />");
    }
  }
}
