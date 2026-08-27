package org.example;

import java.util.HashMap;
import java.util.Map;

public class ObjectUtils {

    static Map<Object, Integer> countElements(Object[] list) {
        Map<Object, Integer> map = new HashMap<>();

        for (Object o : list) {
            map.put(o, map.getOrDefault(o, 0) + 1);
        }

        return map;
    }

}
