package com.example.test_api_project.may_2025.basic_java;

public class DeepCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        AddressD addr = new AddressD("Delhi");
        PersonD p1 = new PersonD("Lincon", addr);
        PersonD p2 = (PersonD) p1.clone();

        p2.addressD.city = "Mumbai";
        System.out.println(p1.addressD.city);
    }
}

class AddressD implements Cloneable {
    String city;

    public AddressD(String city) {
        this.city = city;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new AddressD(this.city);
    }
}

class PersonD implements Cloneable{
    String name;
    AddressD addressD;

    public PersonD(String name, AddressD addressD) {
        this.name = name;
        this.addressD = addressD;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        PersonD personD = (PersonD) super.clone();
        personD.addressD = (AddressD) addressD.clone();
        return personD;
    }
}
