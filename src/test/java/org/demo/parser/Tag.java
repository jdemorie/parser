package org.demo.parser;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Tag {
  private final String tagName;
  private String tagValue;
  private final Map<String, String> attributes = new HashMap<>();

  public Tag(String tagName) {
    this.tagName = tagName;
  }

  public void addAttribute(String attributeName, String attributeValue) {
    attributes.put(attributeName, attributeValue);
  }

  public String getAttributeValue(String attributeName) {
    return attributes.get(attributeName);
  }

  public String tagName() {
    return tagName;
  }

  public String tagValue() {
    return tagValue;
  }

  public void setTagValue(String tagValue) {
    this.tagValue = tagValue;
  }
  
  @Override
  public boolean equals(Object obj) {
    if (obj == this) {
      return true;
    }
    if (obj == null || obj.getClass() != this.getClass()) {
      return false;
    }
    var that = (Tag) obj;
    return Objects.equals(this.tagName, that.tagName) &&
           Objects.equals(this.tagValue, that.tagValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tagName, tagValue);
  }

  @Override
  public String toString() {
    return "Tag[" +
           "tagName=" + tagName + ", " +
           "tagValue=" + tagValue + ']';
  }

}
