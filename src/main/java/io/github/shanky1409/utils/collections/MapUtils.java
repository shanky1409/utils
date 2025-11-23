package io.github.shanky1409.utils.collections;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapUtils {

    public static final String EMPTY = "";
    public static final String SPACE = " ";
    public static final String HYPHEN = "-";
    public static final String COMMA = ",";

    public static boolean isEmpty(Map<?,?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean isNotEmpty(Map<?,?> map) {
        return !isEmpty(map);
    }

    public static <K,V>Set<K> keySet(Map<K,V> map) {
        if (isEmpty(map)) {
            return new HashSet<>();
        }
        return map.keySet();
    }
}
