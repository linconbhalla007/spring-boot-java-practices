package com.example.test_api_project.AI_test;

public class Customer {
    private int id;
    private String customerName;
    private String customerType;
    private double billamount;

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public Customer(int id, String customerName, double billamount , String customerType) {
        this.id = id;
        this.customerName = customerName;
        this.billamount = billamount;
        this.customerType =customerType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBillamount() {
        return billamount;
    }

    public void setBillamount(double billamount) {
        this.billamount = billamount;
    }
}
