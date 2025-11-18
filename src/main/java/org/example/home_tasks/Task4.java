package org.example.home_tasks;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task4 {
    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(4, 5, 6);
        List<Integer> list3 = Arrays.asList(7, 8, 9);

        List<Integer> combined = Stream.of(list1, list2, list3)
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(combined);

        String[][] dataArray = new String[][]{
                {"a", "b"},
                {"c", "d"},
                {"e", "f"},
                {"g", "h"}
        };

        List<String> flatData = Arrays.stream(dataArray)
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());
        System.out.println(flatData);

        ArrayList<Integer> numbersList = new ArrayList<>(Arrays.asList(1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7));

        List<Integer> distinctNumbers = numbersList.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(distinctNumbers);

        Map<Integer, Long> occurrences = numbersList.stream()
                .collect(Collectors.groupingBy(n -> n , Collectors.counting()));
        System.out.println(occurrences);

    }
}
