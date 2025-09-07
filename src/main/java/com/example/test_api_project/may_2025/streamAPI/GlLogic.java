package com.example.test_api_project.may_2025.streamAPI;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class GlLogic {

//    list of employees ID,Name,age email,
////    age is optional
////    return list employee email age>30
///

public static void getListEmployee(List<Employee1> emp){
  List<String> depatMents = emp.stream()
          .filter(Objects::nonNull)
          .filter(e-> e.getAge() != null && e.getAge()>30)
          .map(Employee1::getDepartment).collect(Collectors.toList());

}
public static void main(String[] args) {


}

}

class Employee1 {
    String name;
    Integer age;
    double salary;
    String department;

    public Employee1(String name, int age, double salary, String department) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
