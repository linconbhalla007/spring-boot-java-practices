package com.example.test_api_project;

public class StudentDTO {
    int subj1Marks;
    int subj2Marks;
    int lang1Marks;
    int age;

    public StudentDTO(int subj1Marks, int subj2Marks, int lang1Marks, int age) {
        this.subj1Marks = subj1Marks;
        this.subj2Marks = subj2Marks;
        this.lang1Marks = lang1Marks;
        this.age = age;
    }

    @Override
    public String toString() {
        return "StudentDTO{" +
                "subj1Marks=" + subj1Marks +
                ", subj2Marks=" + subj2Marks +
                ", lang1Marks=" + lang1Marks +
                ", age=" + age +
                '}';
    }
}
