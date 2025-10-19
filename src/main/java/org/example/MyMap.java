package org.example;

import java.util.HashMap;
import java.util.Map;

public class MyMap {
    public <T> Map<T, Integer> countElementFrequencies(T[] elements) {

        Map<T, Integer> frequencies = new HashMap<>();

        for (T element : elements) {
            frequencies.put(element, frequencies.getOrDefault(element, 0) + 1);
        }

        return frequencies;
    }
}
