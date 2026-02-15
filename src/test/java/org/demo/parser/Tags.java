package org.demo.parser;

import java.util.HashMap;
import java.util.Map;

public class Tags {
  private final Map<String, String> tags = new HashMap<>();

  public String getValue(String tagName) {
    return tags.get(tagName);
  }

  public void addTag(String tagName, String tagValue) {
    tags.put(tagName, tagValue);
  }
}
