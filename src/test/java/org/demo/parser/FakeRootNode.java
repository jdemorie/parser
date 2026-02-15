package org.demo.parser;

import org.xml.sax.Attributes;

public class FakeRootNode extends DefaultXmlNode {
  private final Tags tags = new Tags();

  public FakeRootNode(String currentTagName) {
    super(currentTagName);
  }

  public String getTagValue(String tagName) {
    Tag tag = getTag(tagName);
    return tag.tagValue();
  }

  public Tag getTag(String tagName) {
    return tags.getTag(tagName);
  }

  @Override
  public XmlNode getSubNode(String childName, Attributes xmlAttrs) {
    if (childName.equals("person")) {
      return new PersonNode(tags);
    }
    return SilentXmlNode.INSTANCE;
  }
}
