package com.example.test_api_project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StudentTest {
    public static void main(String[] args) {
        List<StudentDTO> studentData =  Arrays.asList(new StudentDTO(80,90,89,25),
        new StudentDTO(85,85,89,20),
        new StudentDTO(87,80,83,19),
        new StudentDTO(87,80,83,19));

        List<StudentDTO> sortedList =  studentData.stream().sorted(
                Comparator.comparingInt((StudentDTO s)-> s.subj1Marks + s.subj2Marks)
                        .thenComparingInt(s-> s.lang1Marks)
                        .thenComparingInt(s->s.age)
        ).collect(Collectors.toList());

        sortedList.forEach(System.out::println);

    }
}
