package org.demo.parser;

import org.xml.sax.Attributes;

import java.util.Optional;

public class NameNode extends DefaultXmlNode {
  public static final String FIRST = "first";
  public static final String LAST = "last";
  private final Tags tags;
  private final Tag tag;

  public NameNode(Tags tags, Attributes xmlAttrs) throws XmlParsingException {
    super("name");
    this.tags = tags;
    this.tag = new Tag(getCurrentTagName());
    Optional<String> firstAttributeValue = XmlUtils.getOptionalAttrValue(FIRST, xmlAttrs);
    Optional<String> lastAttributeValue = XmlUtils.getOptionalAttrValue(LAST, xmlAttrs);
    firstAttributeValue.ifPresent(s -> tag.addAttribute(FIRST, s));
    lastAttributeValue.ifPresent(s -> tag.addAttribute(LAST, s));
  }

  @Override
  public void setValue(String value) {
    tag.setTagValue(value);
  }

  @Override
  public void complete() {
    tags.addTag(tag);
  }
}
