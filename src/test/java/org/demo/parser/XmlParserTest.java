package org.demo.parser;

import org.junit.jupiter.api.Test;

public class XmlParserTest {
  @Test
  void givenAnXmlParserWhenIParseAnXmlThenIGetTheExpectedResult() throws Exception {
    String xml = """
        <person>
         <name>John Doe</name>
         <age>30</age>
        </person>""";
    XmlParserScenario scenario = new XmlParserScenario();
    scenario.givenAnXmlParser()
        .whenIParseAnXml(xml)
        .thenTheTagValueShouldBe("name", "John Doe")
        .thenTheTagValueShouldBe("age", "30");
  }

  @Test
  void givenAnXmlParserWhenIParseAnXmlWithAttributesThenIGetTheExpectedResult() throws Exception {
    String xml = """
        <person>
          <name first="John" last="Doe"/>
        </person>""";
    XmlParserScenario scenario = new XmlParserScenario();
    scenario.givenAnXmlParser()
        .whenIParseAnXml(xml)
        .thenTheTagAttributeShouldBe("name", "first", "John")
        .thenTheTagAttributeShouldBe("name", "last", "Doe");
  }
}
