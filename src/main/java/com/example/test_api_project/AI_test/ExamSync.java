package com.example.test_api_project.AI_test;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ExamSync {
    //1.It,admindepartmnet, sales depatm,ent,HRdepartment
    public static void main(String[] args) {

        FiratInterface func = (message)->{
            System.out.println("Message:"+message);
        };
        func.display("Its Function interface ");

        List<Persno>  persondata = new ArrayList<>();
        persondata.add(new Persno(1,"Lincon","IT"));
        persondata.add(new Persno(2,"Happy","HR Department"));
        persondata.add(new Persno(3,"ravi","Sales Department"));
        persondata.add(new Persno(4,"Joginder","IT"));
        persondata.add(new Persno(5,"Simran","Admin Department"));

        List<String> departMnetOrder = Arrays
                .asList("IT","Admin Department","Sales Department","HR Department");

        Comparator<Persno> sortedOrder =Comparator
                .comparingInt(person->departMnetOrder.indexOf(person.getDepartMent()));

        persondata.sort(sortedOrder);
        for(Persno p: persondata){
            System.out.println("Depat name:"+p.getDepartMent()+ "-Name-"+p.getName());
        }
        //LateLogout Employee
        List<Employee> employeeList =Arrays.asList(
                (new Employee(1,"lincob", LocalTime.of(9,0),LocalTime.of(18,0))),
                (new Employee(1,"Bob", LocalTime.of(10,0),LocalTime.of(22,30))),
                (new Employee(1,"Nitin", LocalTime.of(9,30),LocalTime.of(19,0))),
                (new Employee(1,"Amit", LocalTime.of(9,30),LocalTime.of(20,0)))
        );
        LocalTime cutOffTime = LocalTime.of(18,0);

        Comparator<Employee> logOffTime =  (emp1,emp2)->emp1.getLogOffTime().compareTo(emp2.getLogOffTime());

        List<String> lateLogOff = employeeList.stream()
                .filter(employee -> employee.getLogOffTime().isAfter(cutOffTime))
                .sorted(Comparator.comparing(Employee::getLogOffTime))
                .map(Employee::getName)
                .collect(Collectors.toList());

        for(String name: lateLogOff){
            System.out.println("Late Logoff:"  +name);
        }
    }
}
