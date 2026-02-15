package org.demo.parser;

public class NameNode extends DefaultXmlNode {
  private final Tags tags;

  public NameNode(Tags tags) {
    super("name");
    this.tags = tags;
  }

  @Override
  public void setValue(String value) {
    tags.addTag(getCurrentTagName(), value);
  }
}
