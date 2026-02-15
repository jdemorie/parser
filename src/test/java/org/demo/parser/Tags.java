package org.demo.parser;

import java.util.HashMap;
import java.util.Map;

public class Tags {
  private final Map<String, Tag> tags = new HashMap<>();

  public void addTag(Tag tag) {
    tags.put(tag.tagName(), tag);
  }

  public Tag getTag(String tagName) {
    return tags.get(tagName);
  }
}
