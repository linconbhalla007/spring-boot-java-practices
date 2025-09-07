package com.example.test_api_project.controller.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Employeetest {
    public static void main(String[] args) {
        Employee e1 =new Employee();
        e1.setName("Rekha");
        e1.setAge(31);
        e1.setId(1);

        Employee e2= new Employee();
        e2.setName("Lincon");
        e2.setAge(41);
        e2.setId(14);

        List<Employee> empList = new ArrayList<>();
        for(int i=0 ;i<=100;i++){
            Employee e =new Employee();
            e.setName("Employee-"+i);
        }


        System.out.println("output of--"+e1.getName()+"--ID--"+e1.getId());
    }
}
