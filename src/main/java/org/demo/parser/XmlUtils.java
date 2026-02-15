package org.demo.parser;

import org.xml.sax.Attributes;

public class XmlUtils {
  private XmlUtils() {
  }

  public static String getNonEmptyAttrValue(String xmlAttrName, Attributes xmlAttributes) throws XmlParsingException {
    String attrValue = getAttrValue(xmlAttrName, xmlAttributes);
    if (attrValue.isEmpty()) {
      throw new XmlParsingException("Attribute '" + xmlAttrName + "' cannot be empty");
    }
    return attrValue;
  }

  public static String getAttrValue(String xmlAttrName, Attributes xmlAttributes) throws XmlAttributeNotFoundException {
    String val = xmlAttributes.getValue(xmlAttrName);
    if (val == null) {
      throw new XmlAttributeNotFoundException(xmlAttrName);
    }
    return val;
  }
}
