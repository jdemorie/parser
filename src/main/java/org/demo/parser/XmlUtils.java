package org.demo.parser;

import org.xml.sax.Attributes;

import java.util.Optional;

public class XmlUtils {
  private XmlUtils() {
  }

  public static Optional<String> getOptionalAttrValue(String xmlAttrName, Attributes xmlAttributes) throws XmlParsingException {
    String attrValue = xmlAttributes.getValue(xmlAttrName);
    if (attrValue != null) {
      return Optional.of(attrValue);
    }
    return Optional.empty();
  }
}
