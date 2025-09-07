package com.example.test_api_project.RekhaTution;


import com.example.test_api_project.RekhaTution.samples.A;
import com.example.test_api_project.RekhaTution.samples.B;

import java.util.ArrayList;
import java.util.List;

public class RekhaMain {
    static String phonenNumber;
    public static void getStatic(){
        System.out.println("This is main Class");
        A.callStaticMethod();
        B.callBClassStaticMethod();
        List<String> stringLiost =new ArrayList<>();
    }

    public void getNonstatic(){

    }




    public static void main(String[] args) {
       getStatic();
       RekhaMain rekhaMain =new RekhaMain();
       rekhaMain.getNonstatic();

    }
}
