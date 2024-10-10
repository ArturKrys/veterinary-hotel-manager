package hva.util;

import hva.util.NaturalTextComparator;

import java.util.Map;
import java.util.TreeMap;

import java.io.Serializable;

public class Utility implements Serializable {
  public static <T> Map<String, T> filterTreeMap(Map<String, T> originalMap, String[] keys) {
    Map<String, T> filteredMap = new TreeMap<>(new NaturalTextComparator());

    if (keys == null) return filteredMap;

    for (String key : keys) {
        if (originalMap.containsKey(key)) {
            filteredMap.put(key, originalMap.get(key));
        }
    }

    return filteredMap;
  }
}
