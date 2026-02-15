package org.demo.parser;

import org.xml.sax.Attributes;

public class PersonNode extends DefaultXmlNode {
  private final Tags tags;

  public PersonNode(Tags tags) {
    super("person");
    this.tags = tags;
  }

  @Override
  public XmlNode getSubNode(String childName, Attributes xmlAttrs) throws XmlParsingException {
    if (childName.equals("name")) {
      return new NameNode(tags, xmlAttrs);
    }
    if (childName.equals("age")) {
      return new AgeNode(tags);
    }
    return SilentXmlNode.INSTANCE;
  }
}
