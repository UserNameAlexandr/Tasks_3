package org.example;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Integer[] array = {23, 2, 23, 2, 5, 4, 4};
        MyMap map = new MyMap();
        Map<Integer, Integer> frequencyElements = map.countElementFrequencies(array);
        System.out.println(frequencyElements);
    }
}