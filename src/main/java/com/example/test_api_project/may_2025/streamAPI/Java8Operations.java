package com.example.test_api_project.may_2025.streamAPI;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8Operations {
    public static void main(String[] args) {
        // allEmployeeDataExample();
        //findFirstNonRepetedCharacter();
        //partiationStudent();
        //groupNameFirstLetter();
       // findNonRepetedWord();
        sequenceCharNumber();

    }

    private static void sequenceCharNumber() {
        String input = "a,a,b,b,c,d,a,d,e,e,e,c,e";
        String result  = Arrays.stream(input.split(","))
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry->entry.getValue()==1?entry.getKey():entry.getKey()+entry.getValue())
                .collect(Collectors.joining());
        System.out.println("StringNumber::"+result);
    }

    private static void findNonRepetedWord() {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "grapes"};

        Optional<String> nonRepeted = Arrays.stream(words)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1)
                .map(Map.Entry::getKey).findFirst();
    }

    private static void groupNameFirstLetter() {
        List<String> names = Arrays.asList("Raj", "Lincon", "Rnu", "Rekha", "Manish", "Happy");

        Map<Character,List<String>> groupName = names.stream()
                .collect(Collectors.groupingBy(name->name.charAt(0)));
        System.out.println(groupName);
    }

    private static void partiationStudent() {
//        Map<Boolean, List<Student>> partitioned = students.stream()
//                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 40));
    }

    private static void findFirstNonRepetedCharacter() {
        String str = "lliinncc";
        Character c = str.chars()
                .mapToObj(ch->(char)ch)
                .collect(Collectors.groupingBy(Function.identity()
                , LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter((e)->e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("Non Repedted Char:"+c);
    }

    public static void allEmployeeDataExample(){
        List<Employee> employeeList = Arrays.asList(new Employee("Alice", 30, 60000, "IT"),
                new Employee("Bob", 28, 55000, "HR"),
                new Employee("Charlie", 35, 75000, "IT"),
                new Employee("David", 40, 50000, "Finance"),
                new Employee("Eve", 29, 85000, "IT"),
                new Employee("Frank", 32, 40000, "IT"),
                new Employee("George", 26, 55000, "IT"));

        /** Sorted Based On name,age,salary***/
        List<Employee> sortedList = employeeList.stream()
                .sorted(
                        Comparator.comparing(Employee::getName)
                                .thenComparing(Employee::getAge)
                                .thenComparing(Employee::getSalary)
                ).collect(Collectors.toList());

        sortedList.forEach(s->System.out.println(s.age));

        /*** thired Highest Salary ****/
        int highestSal3rd = employeeList.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(2)
                .mapToInt(e->(int)e.getSalary())
                .findFirst()
                .orElse(0);

        /** filter emply depat=IT and Sal>50k***/
        employeeList.stream()
                .filter(e -> e.department.equalsIgnoreCase("IT") && e.salary > 50000)
                .forEach(System.out::println);

        /**Group employees by department***/
        Map<String,List<Employee>> groupedEmp = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        groupedEmp.forEach((department, employees) -> {
            System.out.println("Department: " + department);
            employees.forEach(emp -> System.out.println("  " + emp));
        });


        /** Find the highest paid employee in each department **/
        Map<String, Optional<Employee>> deptHighestSal = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                ,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        //System.out.println("Deapt High Sal: "+deptHighestSal);
        deptHighestSal.forEach((department, employeeOpt) -> {
            System.out.println("Department: " + department);
            employeeOpt.ifPresentOrElse(
                    emp -> System.out.println("  Highest Paid Employee: " + emp),
                    () -> System.out.println("  No employee in this department.")
            );
        });
    }
}

class Employee {
    String name;
    int age;
    double salary;
    String department;

    public Employee(String name, int age, double salary, String department) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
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
