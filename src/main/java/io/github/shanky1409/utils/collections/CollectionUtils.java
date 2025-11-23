package io.github.shanky1409.utils.collections;

import java.util.*;

public class CollectionUtils {

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isNotEmpty(Collection<?> collection) {
        return !isEmpty(collection);
    }

    public static <T> boolean isEmptyArray(T[] array) {
        return array == null || array.length == 0;
    }

    public static <T> boolean isNotEmptyArray(T[] array) {
        return !isEmptyArray(array);
    }

    public static void reverseArray(Object[] array) {

        if (array == null || array.length == 0) return;

        int left = 0;
        int right = array.length - 1;

        while(left<right) {
            Object temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    public static void reverseList(List<Object> list) {
        if (isEmpty(list)) return;
        int left = 0;
        int right = list.size()-1;
        while(left<right) {
            Object temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }
    }

    public static Map<Object, Integer> getFrequencyMap(Object[] array) {
        if (array == null || array.length == 0) {
            return Collections.emptyMap();
        }
        Map<Object, Integer> freqMap = new LinkedHashMap<>();
        for(Object obj : array) {
            freqMap.put(obj, freqMap.getOrDefault(obj, 0) + 1);
        }
        return freqMap;
    }

    public static int getFreq(Object[] array, Object key) {
        Map<Object, Integer> freqMap = getFrequencyMap(array);
        return freqMap.getOrDefault(key, 0);
    }

    public static Map<Object, Integer> getFrequencyMap(Collection<?> collection) {
        if (isEmpty(collection)) {
            return Collections.emptyMap();
        }

        Map<Object, Integer> freqMap = new LinkedHashMap<>();

        Iterator<?> iterator = collection.iterator();
        while (iterator.hasNext()) {
            freqMap.put(iterator.next(), freqMap.getOrDefault(iterator.next(), 0) + 1);
        }
        return freqMap;
    }

    public static int getFreq(Collection<?> collection, Object key) {
        Map<Object, Integer> freqMap = getFrequencyMap(collection);
        return freqMap.getOrDefault(key, 0);
    }


    public static <T> Collection<T> union(final Collection<T> a, final Collection<T> b) {
        if (a == null && b == null) {
            return Collections.emptyList();
        }
        if (isEmpty(a)) {
            return new ArrayList<>(b);
        }
        if (isEmpty(b)) {
            return new ArrayList<>(a);
        }

        Set<T> set = new LinkedHashSet<>(a);
        set.addAll(b);
        return new ArrayList<>(set);
    }

    public static <T> Collection<T> intersection(final Collection<T> a, final Collection<T> b) {
        if (isEmpty(a) || isEmpty(b)) {
            return Collections.emptyList();
        }

        Set<T> set = new LinkedHashSet<>(a);
        set.retainAll(b);
        return new ArrayList<>(set);
    }

    public <T> boolean areDisjoint(final Collection<T> a, final Collection<T> b) {
        if(isEmpty(a) || isEmpty(b)){
            return true;
        }
        Collection<T> intersection = intersection(a, b);
        return isEmpty(intersection);
    }

    public <T> List<T> getList(T... objects) {
        if (isEmptyArray(objects)) {
            return Collections.emptyList();
        }
        List<T> list = new ArrayList<>();
        Collections.addAll(list, objects);
        return list;
    }
}
