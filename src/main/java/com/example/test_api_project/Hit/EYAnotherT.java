package com.example.test_api_project.Hit;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Predicate;

public class EYAnotherT {
    public static void main(String[] args) {
        List<Integer> dataList = Arrays.asList(1,3,4,5,6,7,8,9,10,22);

        Predicate<Integer> evenNumber = num->num%2==0;
        List<Integer> filterList =dataList.stream().filter(evenNumber)
                .collect(Collectors.toList());
        filterList.forEach(n->System.out.println("Filter Item"+n));


        List<Integer> squar = filterList.stream().map(num -> num*num).collect(Collectors.toList());
        squar.forEach(n->System.out.println("Squar: "+n));

    }
}
