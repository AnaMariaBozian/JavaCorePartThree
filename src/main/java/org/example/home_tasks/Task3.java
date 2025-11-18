package org.example.home_tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Task3 {
    public static void main(String[] args) {

        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");

        memberNames.stream()
                .filter(name -> name.startsWith("A") && name.length() > 5)
                .map(String::toLowerCase)
                .sorted()
                .forEach(System.out::println);

        boolean anyNameHasS = memberNames.stream()
                .anyMatch(name -> name.startsWith("S") || name.contains("s"));
        System.out.println("any match result: " + anyNameHasS);

        boolean allNamesHaveS = memberNames.stream()
                .allMatch(name -> name.startsWith("S") || name.contains("s"));
        System.out.println("all match result: " + allNamesHaveS);

        boolean noneHaveH = memberNames.stream()
                .noneMatch(name -> name.contains("H"));
        System.out.println("none match result: " + noneHaveH);

        long countA = memberNames.stream()
                .filter(name -> name.startsWith("A") || name.startsWith("a"))
                .count();
        System.out.println("number of names that start with A: " + countA);

        Optional<String> firstL = memberNames.stream()
                .filter(name -> name.startsWith("L") || name.startsWith("l"))
                .findFirst();
        System.out.println("first name that starts with L: ");
        firstL.ifPresent(System.out::println);

    }
}
