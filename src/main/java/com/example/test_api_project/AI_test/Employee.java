package com.example.test_api_project.AI_test;

import java.time.LocalTime;

public class Employee {
    int age;
    String name;

    LocalTime loginTime;
    LocalTime logOffTime;

    //login and logout


    public Employee(int age, String name, LocalTime loginTime, LocalTime logOffTime) {
        this.age = age;
        this.name = name;
        this.loginTime = loginTime;
        this.logOffTime = logOffTime;
    }

    public Employee(int age, String name) {
        this.age = age;
        this.name = name;
    }


    public LocalTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(LocalTime loginTime) {
        this.loginTime = loginTime;
    }

    public LocalTime getLogOffTime() {
        return logOffTime;
    }

    public void setLogOffTime(LocalTime logOffTime) {
        this.logOffTime = logOffTime;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
