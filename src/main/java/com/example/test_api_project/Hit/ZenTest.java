package com.example.test_api_project.Hit;
//string strv="abc";
//WAP to alll the combination of character of given string maximum combination
public class ZenTest {

    public static void getData(String str){
        getCombinantion("",str);
    }

    public static void getCombinantion(String prifix,String str){

        if(str.length()==0){
            System.out.println(prifix);
        }else {
            for(int i=0;i<str.length();i++){
                getCombinantion(prifix+str.charAt(i),str.substring(0,1)+str.substring(i+1));
            }
        }
    }


    public static void main(String[] args) {
        String str = "abc";
        getData(str);
    }
}
