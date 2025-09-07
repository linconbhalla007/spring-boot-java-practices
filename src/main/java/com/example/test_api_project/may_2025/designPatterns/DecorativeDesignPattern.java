package com.example.test_api_project.may_2025.designPatterns;

/** this is type or stracture Design Pattern***/
public class DecorativeDesignPattern {
    public static void main(String[] args) {
        Coffee simpleCoffee = new SimpleCoffee();
        simpleCoffee =new MilkCoffee(simpleCoffee);
        simpleCoffee =new CreamCoffee(simpleCoffee);

        System.out.println(simpleCoffee.description());
        System.out.println(""+simpleCoffee.getCost());
    }
}

interface Coffee{
    String description();
    int getCost();
}

class SimpleCoffee implements Coffee{

    @Override
    public String description() {
        return "This Is Coffee";
    }

    @Override
    public int getCost() {
        return 10;
    }
}

abstract class CoffeeDecorative implements Coffee{
   protected Coffee coffee;

    public CoffeeDecorative(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String description() {
        return coffee.description();
    }

    @Override
    public int getCost() {
        return coffee.getCost();
    }
}

class MilkCoffee extends CoffeeDecorative{

    public MilkCoffee(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return super.description()+"Mild added";
    }

    @Override
    public int getCost() {
        return super.getCost()+10;
    }
}

class CreamCoffee extends CoffeeDecorative{

    public CreamCoffee(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String description() {
        return super.description()+"Added Cream";
    }

    @Override
    public int getCost() {
        return super.getCost()+100;
    }
}
