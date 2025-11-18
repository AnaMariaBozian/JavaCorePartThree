package org.example.streams;

import java.util.List;
import java.util.stream.Collectors;

import static org.example.streams._Stream.Gender.*;

public class _Stream {
    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("Ana", FEMALE),
                new Person("Victor", MALE),
                new Person("Jenea", MALE),
                new Person("Denis", MALE),
                new Person("Katea", FEMALE)
        );

        people.stream()
                .map(person -> person.name)
                .mapToInt(String::length)
                .forEach(System.out::println);
    }

    static class Person{
        private final String name;
        private final Gender gender;

        Person(String name, Gender gender){
            this.name = name;
            this.gender = gender;
        }

        public String toString(){
            return "Person: " + name + " " + gender;
        }
    }

    enum Gender{
        MALE, FEMALE
    }
}
