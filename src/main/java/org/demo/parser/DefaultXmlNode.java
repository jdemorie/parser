package org.demo.parser;

import org.xml.sax.Attributes;

public class DefaultXmlNode implements XmlNode {
  private final String currentTagName;

  public DefaultXmlNode(String currentTagName) {
    this.currentTagName = currentTagName;
  }

  @Override
  public XmlNode getSubNode(String childName, Attributes xmlAttrs) throws XmlParsingException {
    return SilentXmlNode.INSTANCE;
  }

  @Override
  public String getCurrentTagName() {
    return currentTagName;
  }

  @Override
  public void setValue(String value) {
  }

  @Override
  public void complete() {
  }
}
