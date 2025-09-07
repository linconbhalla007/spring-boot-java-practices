package com.example.test_api_project.AI_test;

public class Persno {
    private int id;
    private String name;
    private String departMent;

    public Persno(int id, String name, String departMent) {
        this.id = id;
        this.name = name;
        this.departMent = departMent;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartMent() {
        return departMent;
    }

    public void setDepartMent(String departMent) {
        this.departMent = departMent;
    }
}
