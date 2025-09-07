package com.example.test_api_project.AI_test;

public class ServiceB {
    public final JUMIo jumIo;

    public ServiceB(JUMIo jumIo) {
        this.jumIo = jumIo;
    }
    public int doSomething(){
        try{
           int data =  Integer.parseInt(jumIo.getSomeData());
           return data;
        }catch (NumberFormatException e){
            return -1;
        }
       // return  Integer.parseInt(jumIo.getSomeData());
    }
}
