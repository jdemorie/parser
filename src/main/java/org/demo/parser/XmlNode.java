package org.demo.parser;

import org.xml.sax.Attributes;

public interface XmlNode {
  XmlNode getSubNode(String childName, Attributes xmlAttrs) throws XmlParsingException;

  String getCurrentTagName();

  void setValue(String value) throws XmlParsingException;

  void complete() throws XmlParsingException;
}
