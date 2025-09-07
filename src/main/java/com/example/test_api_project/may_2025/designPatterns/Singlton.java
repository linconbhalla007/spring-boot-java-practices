package com.example.test_api_project.may_2025.designPatterns;

public class Singlton {
    public static void main(String[] args) {
        SingltonCheck s1 = SingltonCheck.getInstance();
        SingltonCheck s2 = SingltonCheck.getInstance();
        System.out.println(""+ (s1==s2));
    }

}

class SingltonCheck{
    private static SingltonCheck instance;

    private SingltonCheck(){

    }

    public static SingltonCheck getInstance(){
        if(instance==null){
            instance= new SingltonCheck();
        }
        return instance;
    }


}
