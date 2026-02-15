package org.demo.parser;

import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class XmlParserScenario {
  private XmlParser xmlParser;
  private FakeRootNode rootNode;

  public XmlParserScenario givenAnXmlParser() {
    xmlParser = new XmlParser();
    this.rootNode = new FakeRootNode("root");
    return this;
  }

  public XmlParserScenario whenIParseAnXml(String xml) throws Exception {
    xmlParser.parse(rootNode, new StringReader(xml));
    return this;
  }

  public XmlParserScenario thenTheTagValueShouldBe(String tagName, String expectedTagValue) {
    assertEquals(expectedTagValue, rootNode.getTagValue(tagName));
    return this;
  }

  public XmlParserScenario thenTheTagAttributeShouldBe(String tagName, String attributeName, String expectedAttributeValue) {
    Tag tag = rootNode.getTag(tagName);
    assertEquals(expectedAttributeValue, tag.getAttributeValue(attributeName));
    return this;
  }
}
