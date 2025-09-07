package com.example.test_api_project.RekhaTution.samples;

public class CommonThings {

    public String doYoga(){
        return "improve health";
    }
    public String meditation(){
        return "Shanti";
    }
    public void driving(){
        System.out.println("mera pati ni sikhata");

    }
    public String removeOcd(){
        return "life m sb thk ho jaega";

    }
    public int doStudy(String topic){
        return 1000;
    }
    public int doStudy(String topic, int hours){
        return topic.length()+hours;
    }
    public int sum(int a, int b, int c){
        return a+b+c;
    }
    public int cube(int m){
        return m*m*m;
    }
    public boolean doPractice(String str){
        if (str.equalsIgnoreCase("Java")){
            return true;
        }
        else {
            return false;
        }
    }
    public boolean isValidAmount(int amount){
        if(amount>=10000){
            return true;
        }
        else {
            return false;
        }
    }
}
