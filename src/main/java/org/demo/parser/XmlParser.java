package org.demo.parser;

import org.apache.xerces.parsers.SAXParser;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import java.io.Reader;
import java.util.Stack;

public class XmlParser extends DefaultHandler {
  private final Stack<XmlNode> nodesStack = new Stack<>();
  private final SAXParser parser = new SAXParser();
  private final StringBuffer charBuffer;

  public XmlParser() {
    parser.setErrorHandler(this);
    parser.setContentHandler(this);
    charBuffer = new StringBuffer();
  }

  public void parse(XmlNode rootNode, Reader reader) throws XmlParsingException {
    parseXml(rootNode, new InputSource(reader));
  }

  private void parseXml(XmlNode rootNode, InputSource in) throws XmlParsingException {
    nodesStack.clear();
    nodesStack.push(rootNode);
    try {
      this.parser.reset();
      this.parser.parse(in);
      rootNode.complete();
    } catch (Exception e) {
      throw new XmlParsingException(e);
    }
  }

  public void startElement(String uri, String local, String qName, Attributes attributes) {
    charBuffer.setLength(0);
    XmlNode currentNode = nodesStack.peek();
    XmlNode child;
    try {
      child = currentNode.getSubNode(local, attributes);
    } catch (XmlParsingException e) {
      child = SilentXmlNode.INSTANCE;
    }
    if (child == null) {
      throw new NullPointerException();
    } else {
      nodesStack.push(child);
    }
  }

  public void characters(char[] chars, int start, int length) throws SAXException {
    charBuffer.append(chars, start, length);
  }

  public void endElement(String uri, String localName, String qName) throws SAXException {
    XmlNode previousNode = (nodesStack.peek());
    try {
      previousNode.setValue(charBuffer.toString());
      charBuffer.setLength(0);
      XmlNode node = nodesStack.pop();
      node.complete();
    } catch (XmlParsingException e) {
      throw new SAXException(e);
    }
  }
}
