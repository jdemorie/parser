package org.demo.parser;

public class XmlParsingException extends Exception {
  public XmlParsingException(Exception e) {
    super(e);
  }

  public XmlParsingException(String message) {
    super(message);
  }
}
