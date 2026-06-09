// The client
public class RenderTree {
  public static void main(String[] args) {
    HTMLElement html = new HTMLElement("html");

    // <head>
    HTMLElement head = new HTMLElement("head");
    HTMLLeaf title = new HTMLLeaf("#text", "Composite Pattern");
    HTMLElement titleTag = new HTMLElement("title");
    titleTag.addChild(title);
    head.addChild(titleTag);
    html.addChild(head);

    // <body>
    HTMLElement body = new HTMLElement("body");

    // <center><img src="clouds.jpg" /></center>
    HTMLElement center = new HTMLElement("center");
    HTMLLeaf img = new HTMLLeaf("img", "");
    img.setAttributes("src", "clouds.jpg");
    center.addChild(img);
    body.addChild(center);

    // <a href="...">Link Name</a>
    HTMLElement anchor = new HTMLElement("a");
    anchor.setAttributes("href", "http://somegreatesite.com");
    anchor.addChild(new HTMLLeaf("#text", "Link Name"));
    body.addChild(anchor);

    // <h1>This is a Header</h1>
    HTMLElement h1 = new HTMLElement("h1");
    h1.addChild(new HTMLLeaf("#text", "This is a Header"));
    body.addChild(h1);

    // <h2>This is a Medium Header</h2>
    HTMLElement h2 = new HTMLElement("h2");
    h2.addChild(new HTMLLeaf("#text", "This is a Medium Header"));
    body.addChild(h2);

    // <b>This is a new paragraph!</b>
    HTMLElement bold1 = new HTMLElement("b");
    bold1.addChild(new HTMLLeaf("#text", "This is a new paragraph!"));
    body.addChild(bold1);

    // <b><i>This is a new sentence...</i></b>
    HTMLElement bold2 = new HTMLElement("b");
    HTMLElement italic = new HTMLElement("i");
    italic.addChild(new HTMLLeaf("#text",
        "This is a new sentence without a paragraph break, in bold italics."));
    bold2.addChild(italic);
    body.addChild(bold2);

    html.addChild(body);

    // ── Paint the entire tree from the root ──
    System.out.println("===== RENDER TREE PAINT OUTPUT =====\n");
    html.paint("");
  }
}
