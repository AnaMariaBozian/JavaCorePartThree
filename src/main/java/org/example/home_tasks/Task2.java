package org.example.home_tasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < 10; i++){
            list.add(i);
        }
        System.out.println(list);

        List<String> myList = Arrays.asList("a1", "a2", "b1", "c2", "c1");
        String[] result = myList.stream()
                .filter(word -> word.startsWith("c"))
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .toArray(String[]::new);

        System.out.println(Arrays.toString(result));

    }
}
