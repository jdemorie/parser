package org.demo.parser;

public class AgeNode extends DefaultXmlNode {
  private final Tags tags;
  private final Tag tag;

  public AgeNode(Tags tags) {
    super("age");
    this.tags = tags;
    this.tag = new Tag(getCurrentTagName());
  }

  @Override
  public void setValue(String value) {
    tag.setTagValue(value);
  }

  @Override
  public void complete() {
    tags.addTag(tag); 
  }
}
