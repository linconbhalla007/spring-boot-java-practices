package com.example.test_api_project.Hit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TCS {

//    I/p - JAVA
//    o/p = j-1, A-2,V-1

    public static void main(String[] args) {

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("Lincon",31));
        empList.add(new Employee("Happy",28));
        empList.add(new Employee("Ritika",39));

        List<Employee> sortedList = empList.stream().filter(employee -> employee.getAge()>30)
                .sorted(Comparator.comparingInt(Employee::getAge)).toList();

        sortedList.forEach(employee -> System.out.println("Name:"+employee.getName()+"--age--"+employee.getAge()));


        String str = "JAVA";
        Map<Character,Long> countChar = str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

countChar.forEach((character,count)->System.out.println("Char:"+character+"--Count--"+count));

    }


}

class Employee{
    private String name;
    private int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
