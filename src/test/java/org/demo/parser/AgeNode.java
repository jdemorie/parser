package org.demo.parser;

public class AgeNode extends DefaultXmlNode {
  private final Tags tags;

  public AgeNode(Tags tags) {
    super("age");
    this.tags = tags;
  }

  @Override
  public void setValue(String value) {
    tags.addTag(getCurrentTagName(), value);
  }
}
