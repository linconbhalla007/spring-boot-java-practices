package com.example.test_api_project.may_2025;

import com.example.test_api_project.may_2025.spring_p.MyFirstAnnotation;

import java.lang.reflect.Method;

public class MyThread {

    @MyFirstAnnotation("This is my First Annotation")
    public void doSomething(){
        System.out.println("This Is annotation Example .....");
    }
    public static void main(String[] args) throws Exception{
        //Read above annotation using refelection

        Method method =  MyThread.class.getMethod("doSomething");
        if(method.isAnnotationPresent(MyFirstAnnotation.class)){
            MyFirstAnnotation myFirstAnnotation = method.getAnnotation(MyFirstAnnotation.class);
            System.out.println("Annotation value:" +myFirstAnnotation.value());
        }

    }
}
