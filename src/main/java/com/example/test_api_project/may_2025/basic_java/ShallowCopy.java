package com.example.test_api_project.may_2025.basic_java;

public class ShallowCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address a1 =  new Address("Rohatk");
        Person p1 =new Person("lincon",a1);
        Person p2 = (Person)p1.clone();
        p2.address.city = "Delhi";
        System.out.println("---"+p2.address.city);

    }
}

class Address{
    String city;

    public Address(String city) {
        this.city = city;
    }
}

class Person implements Cloneable{
    String name;
    Address address;

    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
